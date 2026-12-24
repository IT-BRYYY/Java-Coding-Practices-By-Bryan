
package OOP;

interface QualityCheckable {
    boolean runQualityChecks();
}

enum DeploymentStatus {
    CREATED,
    STAGED,
    PRODUCTION,
    FAILED
}

abstract class SoftwareDeployment implements QualityCheckable {

    private final String applicationName;
    private final String version;
    private DeploymentStatus status;

    public SoftwareDeployment(String applicationName, String version) {
        this.applicationName = applicationName;
        this.version = version;
        this.status = DeploymentStatus.CREATED;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public String getVersion() {
        return version;
    }

    public DeploymentStatus getStatus() {
        return status;
    }

    public void setStatus(DeploymentStatus status) {
        this.status = status;
    }

    public abstract String getDeploymentType();
}

class BackendDeployment extends SoftwareDeployment {

    private final boolean buildSuccessful;
    private final boolean testsSuccessful;

    public BackendDeployment(
            String applicationName,
            String version,
            boolean buildSuccessful,
            boolean testsSuccessful) {

        super(applicationName, version);
        this.buildSuccessful = buildSuccessful;
        this.testsSuccessful = testsSuccessful;
    }

    @Override
    public boolean runQualityChecks() {
        return buildSuccessful && testsSuccessful;
    }

    @Override
    public String getDeploymentType() {
        return "Backend Application";
    }
}

class FrontendDeployment extends SoftwareDeployment {

    private final boolean buildSuccessful;
    private final boolean lintSuccessful;

    public FrontendDeployment(
            String applicationName,
            String version,
            boolean buildSuccessful,
            boolean lintSuccessful) {

        super(applicationName, version);
        this.buildSuccessful = buildSuccessful;
        this.lintSuccessful = lintSuccessful;
    }

    @Override
    public boolean runQualityChecks() {
        return buildSuccessful && lintSuccessful;
    }

    @Override
    public String getDeploymentType() {
        return "Frontend Application";
    }
}

class DeploymentPipeline {

    public void deployToStaging(SoftwareDeployment deployment) {

        System.out.println("\nChecking deployment: "
                + deployment.getApplicationName());

        if (deployment.getStatus() != DeploymentStatus.CREATED) {
            System.out.println("Deployment cannot be started again.");
            return;
        }

        System.out.println("Running quality checks...");

        if (!deployment.runQualityChecks()) {

            deployment.setStatus(DeploymentStatus.FAILED);

            System.out.println("Staging deployment failed.");
            System.out.println("Build or quality checks did not pass.");
            return;
        }

        deployment.setStatus(DeploymentStatus.STAGED);

        System.out.println("Staging deployment successful.");
    }

    public void promoteToProduction(
            SoftwareDeployment deployment,
            boolean managerApproved) {

        System.out.println("\nPromoting "
                + deployment.getApplicationName()
                + " to production...");

        if (deployment.getStatus() != DeploymentStatus.STAGED) {
            System.out.println(
                    "Deployment must successfully reach staging first.");
            return;
        }

        if (!managerApproved) {
            System.out.println("Production deployment denied.");
            System.out.println("Manager approval is required.");
            return;
        }

        deployment.setStatus(DeploymentStatus.PRODUCTION);

        System.out.println("Production deployment successful!");
    }

    public void displayDeployment(SoftwareDeployment deployment) {

        System.out.println("\n===== DEPLOYMENT DETAILS =====");
        System.out.println("Application: "
                + deployment.getApplicationName());
        System.out.println("Version: " + deployment.getVersion());
        System.out.println("Type: " + deployment.getDeploymentType());
        System.out.println("Status: " + deployment.getStatus());
    }
}

public class DeploymentPipelineDemo {

    public static void main(String[] args) {

        DeploymentPipeline pipeline = new DeploymentPipeline();

        SoftwareDeployment backend =
                new BackendDeployment(
                        "Fulvory API",
                        "v1.2.0",
                        true,
                        true
                );

        SoftwareDeployment frontend =
                new FrontendDeployment(
                        "Fulvory Web",
                        "v1.2.0",
                        true,
                        false
                );

        // Backend passes quality checks.
        pipeline.deployToStaging(backend);

        // Production deployment without approval.
        pipeline.promoteToProduction(backend, false);

        // Production deployment with approval.
        pipeline.promoteToProduction(backend, true);

        // Frontend fails its quality checks.
        pipeline.deployToStaging(frontend);

        pipeline.displayDeployment(backend);
        pipeline.displayDeployment(frontend);
    }
}
