package io.jenkins.plugins.credentials.secretsmanager.factory.aws;

import com.cloudbees.plugins.credentials.CredentialsProvider;
import com.cloudbees.plugins.credentials.common.StandardUsernamePasswordCredentials;
import com.cloudbees.plugins.credentials.impl.BaseStandardCredentials;
import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.Extension;
import hudson.util.Secret;
import io.jenkins.plugins.credentials.secretsmanager.AwsCredentialsProvider;
import io.jenkins.plugins.credentials.secretsmanager.Messages;

import javax.annotation.Nonnull;
import java.util.function.Supplier;

public class AwsCredentials extends BaseStandardCredentials implements StandardUsernamePasswordCredentials {

    private final Supplier<Secret> secretAccessKey;
    private final String accessKeyId;

    public AwsCredentials(String id, String description, Supplier<Secret> secretAccessKey, String accessKeyId) {
        super(id, description);
        this.secretAccessKey = secretAccessKey;
        this.accessKeyId = accessKeyId;
    }

    @NonNull
    @Override
    public Secret getPassword() {
        return secretAccessKey.get();
    }

    @NonNull
    @Override
    public String getUsername() {
        return accessKeyId;
    }

    @Extension
    @SuppressWarnings("unused")
    public static class DescriptorImpl extends BaseStandardCredentialsDescriptor {
        @Override
        @Nonnull
        public String getDisplayName() {
            return Messages.awsCredentials();
        }

        @Override
        public String getIconClassName() {
            return "symbol-cloud";
        }

        @Override
        public boolean isApplicable(CredentialsProvider provider) {
            return provider instanceof AwsCredentialsProvider;
        }
    }
}

