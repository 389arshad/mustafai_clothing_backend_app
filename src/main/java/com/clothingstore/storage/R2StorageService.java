package com.clothingstore.storage;

import com.clothingstore.product.ClothingCategory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import java.io.IOException;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.UUID;

@Service
public class R2StorageService {
    private static final Set<String> IMAGE_TYPES = Set.of("image/jpeg", "image/png", "image/webp");
    private final S3Client client;
    private final String bucket;
    private final String publicBaseUrl;

    public R2StorageService(S3Client client, @Value("${app.r2.bucket}") String bucket,
                            @Value("${app.r2.public-base-url}") String publicBaseUrl) {
        this.client = client; this.bucket = bucket; this.publicBaseUrl = publicBaseUrl.replaceAll("/+$", "");
    }

    public String upload(ClothingCategory category, MultipartFile image) {
        return upload(category.getPath(), image);
    }

    public String upload(String folder, MultipartFile image) {
        if (image == null || image.isEmpty()) throw new IllegalArgumentException("An image is required");
        if (!IMAGE_TYPES.contains(image.getContentType())) throw new IllegalArgumentException("Only JPEG, PNG, and WebP images are allowed");
        String extension = image.getContentType().substring("image/".length()).replace("jpeg", "jpg");
        String key = folder.replaceAll("^/+|/+$", "") + "/" + UUID.randomUUID() + "." + extension;
        try {
            client.putObject(PutObjectRequest.builder().bucket(bucket).key(key).contentType(image.getContentType()).build(),
                    RequestBody.fromBytes(image.getBytes()));
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read image upload", exception);
        }
        return publicBaseUrl + "/" + key;
    }

    public void delete(String publicUrl) {
        String key = objectKey(publicUrl);
        try {
            client.deleteObject(DeleteObjectRequest.builder().bucket(bucket).key(key).build());
        } catch (S3Exception exception) {
            throw new IllegalStateException("Could not delete image from R2", exception);
        }
    }

    private String objectKey(String publicUrl) {
        if (publicUrl == null || publicUrl.isBlank()) {
            throw new IllegalArgumentException("Image URL is missing");
        }
        try {
            URI configuredBase = URI.create(publicBaseUrl);
            URI imageUri = URI.create(publicUrl);
            if (!configuredBase.getScheme().equalsIgnoreCase(imageUri.getScheme())
                    || !configuredBase.getHost().equalsIgnoreCase(imageUri.getHost())) {
                throw new IllegalArgumentException("Image URL is not in the configured R2 public bucket");
            }
            String basePath = configuredBase.getPath() == null ? "" : configuredBase.getPath().replaceAll("/+$", "");
            String imagePath = imageUri.getPath() == null ? "" : imageUri.getPath();
            String prefix = basePath + "/";
            if (!imagePath.startsWith(prefix)) {
                throw new IllegalArgumentException("Image URL is not in the configured R2 public bucket");
            }
            String key = URLDecoder.decode(imagePath.substring(prefix.length()), StandardCharsets.UTF_8);
            if (key.isBlank()) throw new IllegalArgumentException("Image object key is missing");
            return key;
        } catch (IllegalArgumentException exception) {
            throw exception;
        } catch (RuntimeException exception) {
            throw new IllegalArgumentException("Invalid image URL", exception);
        }
    }
}
