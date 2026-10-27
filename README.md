# Clothing Store Backend

Spring Boot API for sarees, suits, suit pieces, panties, bras, and dupattas. Each clothing category is stored in its matching MySQL table: `sarees`, `suits`, `suit_pieces`, `panties`, `bras`, or `dupattas`. Product reads are public; product creation, updates, and deletion require an `ADMIN` JWT. Images are uploaded to Cloudflare R2 before the product record is persisted in MySQL.

## Setup

1. Create a MySQL database: `CREATE DATABASE clothing_store;`
2. Copy `src/main/resources/application-example.yml` to `application.yml` and replace every `${...}` value with your environment values (or export those variables).
3. Set a long random `JWT_SECRET` (at least 32 characters) and secure the initial `ADMIN_PASSWORD`.
4. Run `mvn spring-boot:run` with Java 17 or newer.

Cloudflare R2 values: `R2_ENDPOINT` is `https://<account-id>.r2.cloudflarestorage.com`; `R2_PUBLIC_BASE_URL` is your public custom domain or `https://<bucket>.<account-id>.r2.dev` without a trailing slash. Configure CORS on the R2 bucket separately if the browser loads images directly.

## API

| Method | Path | Access |
|---|---|---|
| POST | `/api/auth/login` | Public — validates password and returns JWT |
| POST | `/api/auth/logout` | Authenticated |
| GET | `/api/{sarees,suits,panties,bras,dupattas}` | Public |
| GET | `/api/{category}/{id}` | Public |
| GET | `/api/products/search?category=sarees&color=red` | Public |
| GET | `/api/products/search-by-id-and-color?category=sarees&id=10&color=red` | Public |
| GET | `/api/products/featured?category=sarees` | Public, no pagination |
| GET | `/api/products/suits?page=0&size=12&sort=id,desc` | Public, paginated suits only |
| GET | `/api/products/sarees?page=0&size=12&sort=id,desc` | Public, paginated sarees only |
| GET | `/api/products/dupattas?page=0&size=12&sort=id,desc` | Public, paginated dupattas only |
| GET | `/api/products/bras?page=0&size=12&sort=id,desc` | Public, paginated bras only |
| GET | `/api/products/panties?page=0&size=12&sort=id,desc` | Public, paginated panties only |
| POST | `/api/{category}` multipart/form-data | Admin |
| PUT | `/api/{category}/{id}` multipart/form-data | Admin |
| DELETE | `/api/{category}/{id}` | Admin |
| GET | `/api/suits/{suitId}/parts` | Public |
| POST | `/api/suits/{suitId}/parts?partType=salwar\|payzama\|dupatta` multipart/form-data | Admin |
| PUT | `/api/suits/{suitId}/parts/{partId}` multipart/form-data | Admin |
| DELETE | `/api/suits/{suitId}/parts/{partId}` | Admin |
| GET | `/api/{sarees,suits,panties,bras,dupattas}/{productId}/matching` | Public |
| POST | `/api/{sarees,suits,panties,bras,dupattas}/{productId}/matching` multipart/form-data | Admin |
| PUT | `/api/{sarees,suits,panties,bras,dupattas}/{productId}/matching/{matchingId}` multipart/form-data | Admin |
| DELETE | `/api/{sarees,suits,panties,bras,dupattas}/{productId}/matching/{matchingId}` | Admin |

All collection endpoints are paginated. Use `page` (zero-based), `size`, and `sort` parameters; for example: `/api/sarees?page=0&size=12&sort=id,desc`. Responses include `content`, `totalElements`, `totalPages`, `first`, and `last`. The color search uses exact case-insensitive color matching and supports the same pagination parameters.

The ID-and-color endpoint returns one product only when the product ID and color both match; otherwise it returns `404 Not Found`.

The featured endpoint returns all products whose `is_featured` value is `true`, ordered by `product_number` ascending. Use `category=sarees`, `category=suits`, or another supported category. It returns a plain JSON array without pagination.

Matching product tables are supported through `matchingSarees`, `matchingSuits`, `matchingPanties`, `matchingBras`, and `matchingDupattas`, each with `product_number`, `image_link`, `size`, and `color` in the application model. Each matching table may contain duplicate `product_number` values; every value references a unique product number in its parent table. Run `database-migration-update-matching-sarees.sql` and `database-migration-update-all-matching-tables.sql` after `database-migration-add-matching-tables.sql`, then run `database-migration-reduce-matching-tables.sql` if you want the physical tables to contain only the requested fields. This final migration permanently drops the unused matching columns. Suit parts are stored in `suit_parts`, with one row per part type (`salwar`, `payzama`, or `dupatta`) and a foreign key to `suits.id`; run `database-migration-create-suit-parts.sql` before using the suit-part endpoints.

For create/update, supply form fields `smallOverlayText`, `title`, `description`, `smallDescription`, `color`, `colorHexacode`, `fabricType`, `size`, `price`, `discount`, `purpose`, `isFeatured`, and `productNumber`, plus an `image` file. The `image` is optional on update. When a replacement image is uploaded, the old R2 object is deleted after the database is flushed. Images are stored in the matching R2 folder (for example, `sarees/` for `/api/sarees`). Deleting a product deletes its matching R2 object and database record. The configured `R2_PUBLIC_BASE_URL` must match the hostname used in stored `image_link` URLs. Use `Authorization: Bearer <token>` for admin operations.

Send `{ "username": "admin", "password": "..." }` to `/api/auth/login`. A successful login creates a new server-side session ID. The JWT filter accepts only the latest stored session ID, which automatically invalidates a prior login immediately.

Matching products also store `color_hexacode`, exposed in the API as `colorHexaCode`. Run `database-migration-add-matching-color-hexacode.sql` to add the required column to all matching tables; existing records default to `#000000`.
