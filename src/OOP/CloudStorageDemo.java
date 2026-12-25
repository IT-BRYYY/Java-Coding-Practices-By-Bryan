
package OOP;

import java.util.ArrayList;
import java.util.List;

interface StorageManageable {
    boolean uploadFile(CloudFile file);
    boolean deleteFile(String fileName);
    long getAvailableStorage();
}

class CloudFile {

    private final String fileName;
    private final long fileSize;

    public CloudFile(String fileName, long fileSize) {

        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "File name cannot be empty.");
        }

        if (fileSize <= 0) {
            throw new IllegalArgumentException(
                    "File size must be greater than zero.");
        }

        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    public String getFileName() {
        return fileName;
    }

    public long getFileSize() {
        return fileSize;
    }
}

abstract class CloudAccount implements StorageManageable {

    private final String accountId;
    private final String ownerName;
    private final long storageLimit;

    private long usedStorage;

    private final List<CloudFile> files = new ArrayList<>();

    public CloudAccount(
            String accountId,
            String ownerName,
            long storageLimit) {

        if (storageLimit <= 0) {
            throw new IllegalArgumentException(
                    "Storage limit must be positive.");
        }

        this.accountId = accountId;
        this.ownerName = ownerName;
        this.storageLimit = storageLimit;
        this.usedStorage = 0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public long getUsedStorage() {
        return usedStorage;
    }

    public long getStorageLimit() {
        return storageLimit;
    }

    @Override
    public long getAvailableStorage() {
        return storageLimit - usedStorage;
    }

    @Override
    public boolean uploadFile(CloudFile file) {

        if (file == null) {
            System.out.println("Invalid file.");
            return false;
        }

        for (CloudFile existingFile : files) {

            if (existingFile.getFileName()
                    .equalsIgnoreCase(file.getFileName())) {

                System.out.println("Upload failed: duplicate filename.");
                return false;
            }
        }

        if (file.getFileSize() > getAvailableStorage()) {

            System.out.println("Upload failed: insufficient storage.");
            return false;
        }

        files.add(file);
        usedStorage += file.getFileSize();

        System.out.println("Uploaded successfully: "
                + file.getFileName());

        return true;
    }

    @Override
    public boolean deleteFile(String fileName) {

        for (int i = 0; i < files.size(); i++) {

            CloudFile file = files.get(i);

            if (file.getFileName().equalsIgnoreCase(fileName)) {

                usedStorage -= file.getFileSize();
                files.remove(i);

                System.out.println("Deleted successfully: " + fileName);

                return true;
            }
        }

        System.out.println("Delete failed: file not found.");
        return false;
    }

    public void displayFiles() {

        System.out.println("\n===== FILE LIST =====");

        if (files.isEmpty()) {
            System.out.println("No uploaded files.");
            return;
        }

        for (CloudFile file : files) {

            System.out.println(
                    file.getFileName() + " - "
                            + file.getFileSize() + " MB"
            );
        }
    }

    public void displayStorageInformation() {

        System.out.println("\n===== STORAGE INFORMATION =====");
        System.out.println("Account ID: " + accountId);
        System.out.println("Owner: " + ownerName);
        System.out.println("Account Type: " + getAccountType());

        System.out.println("Storage Limit: "
                + storageLimit + " MB");

        System.out.println("Used Storage: "
                + usedStorage + " MB");

        System.out.println("Available Storage: "
                + getAvailableStorage() + " MB");
    }

    public abstract String getAccountType();
}

class FreeCloudAccount extends CloudAccount {

    public FreeCloudAccount(String id, String owner) {
        super(id, owner, 1000);
    }

    @Override
    public String getAccountType() {
        return "FREE ACCOUNT";
    }
}

class PremiumCloudAccount extends CloudAccount {

    public PremiumCloudAccount(String id, String owner) {
        super(id, owner, 5000);
    }

    @Override
    public String getAccountType() {
        return "PREMIUM ACCOUNT";
    }
}

public class CloudStorageDemo {

    public static void main(String[] args) {

        CloudAccount freeAccount =
                new FreeCloudAccount("ACC-001", "Bryan");

        CloudAccount premiumAccount =
                new PremiumCloudAccount("ACC-002", "Alex");

        CloudFile file1 =
                new CloudFile("portfolio.pdf", 300);

        CloudFile file2 =
                new CloudFile("project.zip", 500);

        CloudFile file3 =
                new CloudFile("database-backup.sql", 400);

        System.out.println("=== BRYAN'S ACCOUNT ===");

        freeAccount.uploadFile(file1);
        freeAccount.uploadFile(file2);

        // This upload exceeds Bryan's remaining storage.
        freeAccount.uploadFile(file3);

        // Delete a file to restore available storage.
        freeAccount.deleteFile("portfolio.pdf");

        // Try uploading the file again.
        freeAccount.uploadFile(file3);

        freeAccount.displayFiles();
        freeAccount.displayStorageInformation();

        System.out.println("\n=== ALEX'S ACCOUNT ===");

        premiumAccount.uploadFile(
                new CloudFile("large-project.zip", 3000)
        );

        premiumAccount.displayFiles();
        premiumAccount.displayStorageInformation();
    }
}
