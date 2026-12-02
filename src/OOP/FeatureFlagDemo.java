package OOP;

abstract class ApplicationFeature {
    private String featureName;
    private boolean enabled;

    public ApplicationFeature(String featureName, boolean enabled) {
        this.featureName = featureName;
        this.enabled = enabled;
    }

    public String getFeatureName() {
        return featureName;
    }

    public boolean isEnabled() {
        return enabled;
    }

    protected void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public abstract boolean canAccess(String userType);

    public void displayInfo() {
        System.out.println("Feature: " + featureName);
        System.out.println("Enabled: " + enabled);
    }
}

interface FeatureToggleable {
    void enableFeature();

    void disableFeature();
}

class PublicApplicationFeature extends ApplicationFeature
        implements FeatureToggleable {

    public PublicApplicationFeature(String featureName, boolean enabled) {
        super(featureName, enabled);
    }

    @Override
    public boolean canAccess(String userType) {
        return isEnabled();
    }

    @Override
    public void enableFeature() {
        setEnabled(true);
        System.out.println("Feature enabled.");
    }

    @Override
    public void disableFeature() {
        setEnabled(false);
        System.out.println("Feature disabled.");
    }
}

class BetaApplicationFeature extends ApplicationFeature
        implements FeatureToggleable {

    public BetaApplicationFeature(String featureName, boolean enabled) {
        super(featureName, enabled);
    }

    @Override
    public boolean canAccess(String userType) {
        return isEnabled() && "BETA".equals(userType);
    }

    @Override
    public void enableFeature() {
        setEnabled(true);
        System.out.println("Beta feature enabled.");
    }

    @Override
    public void disableFeature() {
        setEnabled(false);
        System.out.println("Beta feature disabled.");
    }
}

public class FeatureFlagDemo {
    public static void main(String[] args) {

        ApplicationFeature[] features = {
                new PublicApplicationFeature("Dark Mode", true),
                new BetaApplicationFeature("New Dashboard", false)
        };

        for (ApplicationFeature feature : features) {

            feature.displayInfo();

            System.out.println("Regular User Access: "
                    + feature.canAccess("REGULAR"));

            System.out.println("Beta User Access: "
                    + feature.canAccess("BETA"));

            if (feature instanceof FeatureToggleable) {

                FeatureToggleable toggle =
                        (FeatureToggleable) feature;

                if (!feature.isEnabled()) {
                    toggle.enableFeature();
                } else {
                    toggle.disableFeature();
                }

                System.out.println("After Toggle:");

                feature.displayInfo();

                System.out.println("Regular User Access: "
                        + feature.canAccess("REGULAR"));

                System.out.println("Beta User Access: "
                        + feature.canAccess("BETA"));
            }

            System.out.println();
        }
    }
}