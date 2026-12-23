package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ClientLibrarySettings extends GeneratedMessageLite<ClientLibrarySettings, Builder> implements ClientLibrarySettingsOrBuilder {
    public static final int CPP_SETTINGS_FIELD_NUMBER = 22;
    private static final ClientLibrarySettings DEFAULT_INSTANCE;
    public static final int DOTNET_SETTINGS_FIELD_NUMBER = 26;
    public static final int GO_SETTINGS_FIELD_NUMBER = 28;
    public static final int JAVA_SETTINGS_FIELD_NUMBER = 21;
    public static final int LAUNCH_STAGE_FIELD_NUMBER = 2;
    public static final int NODE_SETTINGS_FIELD_NUMBER = 25;
    private static volatile Parser<ClientLibrarySettings> PARSER = null;
    public static final int PHP_SETTINGS_FIELD_NUMBER = 23;
    public static final int PYTHON_SETTINGS_FIELD_NUMBER = 24;
    public static final int REST_NUMERIC_ENUMS_FIELD_NUMBER = 3;
    public static final int RUBY_SETTINGS_FIELD_NUMBER = 27;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private CppSettings cppSettings_;
    private DotnetSettings dotnetSettings_;
    private GoSettings goSettings_;
    private JavaSettings javaSettings_;
    private int launchStage_;
    private NodeSettings nodeSettings_;
    private PhpSettings phpSettings_;
    private PythonSettings pythonSettings_;
    private boolean restNumericEnums_;
    private RubySettings rubySettings_;
    private String version_ = "";

    private ClientLibrarySettings() {
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public String getVersion() {
        return this.version_;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public ByteString getVersionBytes() {
        return ByteString.copyFromUtf8(this.version_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(String str) {
        Objects.requireNonNull(str);
        this.version_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersionBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.version_ = byteString.toStringUtf8();
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public int getLaunchStageValue() {
        return this.launchStage_;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public LaunchStage getLaunchStage() {
        LaunchStage launchStageForNumber = LaunchStage.forNumber(this.launchStage_);
        return launchStageForNumber == null ? LaunchStage.UNRECOGNIZED : launchStageForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLaunchStageValue(int i) {
        this.launchStage_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLaunchStage(LaunchStage launchStage) {
        this.launchStage_ = launchStage.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLaunchStage() {
        this.launchStage_ = 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean getRestNumericEnums() {
        return this.restNumericEnums_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRestNumericEnums(boolean z) {
        this.restNumericEnums_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRestNumericEnums() {
        this.restNumericEnums_ = false;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasJavaSettings() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public JavaSettings getJavaSettings() {
        JavaSettings javaSettings = this.javaSettings_;
        return javaSettings == null ? JavaSettings.getDefaultInstance() : javaSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJavaSettings(JavaSettings javaSettings) {
        Objects.requireNonNull(javaSettings);
        this.javaSettings_ = javaSettings;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeJavaSettings(JavaSettings javaSettings) {
        Objects.requireNonNull(javaSettings);
        JavaSettings javaSettings2 = this.javaSettings_;
        if (javaSettings2 != null && javaSettings2 != JavaSettings.getDefaultInstance()) {
            this.javaSettings_ = JavaSettings.newBuilder(this.javaSettings_).mergeFrom(javaSettings).buildPartial();
        } else {
            this.javaSettings_ = javaSettings;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJavaSettings() {
        this.javaSettings_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasCppSettings() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public CppSettings getCppSettings() {
        CppSettings cppSettings = this.cppSettings_;
        return cppSettings == null ? CppSettings.getDefaultInstance() : cppSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCppSettings(CppSettings cppSettings) {
        Objects.requireNonNull(cppSettings);
        this.cppSettings_ = cppSettings;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCppSettings(CppSettings cppSettings) {
        Objects.requireNonNull(cppSettings);
        CppSettings cppSettings2 = this.cppSettings_;
        if (cppSettings2 != null && cppSettings2 != CppSettings.getDefaultInstance()) {
            this.cppSettings_ = CppSettings.newBuilder(this.cppSettings_).mergeFrom(cppSettings).buildPartial();
        } else {
            this.cppSettings_ = cppSettings;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCppSettings() {
        this.cppSettings_ = null;
        this.bitField0_ &= -3;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasPhpSettings() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public PhpSettings getPhpSettings() {
        PhpSettings phpSettings = this.phpSettings_;
        return phpSettings == null ? PhpSettings.getDefaultInstance() : phpSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPhpSettings(PhpSettings phpSettings) {
        Objects.requireNonNull(phpSettings);
        this.phpSettings_ = phpSettings;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePhpSettings(PhpSettings phpSettings) {
        Objects.requireNonNull(phpSettings);
        PhpSettings phpSettings2 = this.phpSettings_;
        if (phpSettings2 != null && phpSettings2 != PhpSettings.getDefaultInstance()) {
            this.phpSettings_ = PhpSettings.newBuilder(this.phpSettings_).mergeFrom(phpSettings).buildPartial();
        } else {
            this.phpSettings_ = phpSettings;
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPhpSettings() {
        this.phpSettings_ = null;
        this.bitField0_ &= -5;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasPythonSettings() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public PythonSettings getPythonSettings() {
        PythonSettings pythonSettings = this.pythonSettings_;
        return pythonSettings == null ? PythonSettings.getDefaultInstance() : pythonSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPythonSettings(PythonSettings pythonSettings) {
        Objects.requireNonNull(pythonSettings);
        this.pythonSettings_ = pythonSettings;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePythonSettings(PythonSettings pythonSettings) {
        Objects.requireNonNull(pythonSettings);
        PythonSettings pythonSettings2 = this.pythonSettings_;
        if (pythonSettings2 != null && pythonSettings2 != PythonSettings.getDefaultInstance()) {
            this.pythonSettings_ = PythonSettings.newBuilder(this.pythonSettings_).mergeFrom(pythonSettings).buildPartial();
        } else {
            this.pythonSettings_ = pythonSettings;
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPythonSettings() {
        this.pythonSettings_ = null;
        this.bitField0_ &= -9;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasNodeSettings() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public NodeSettings getNodeSettings() {
        NodeSettings nodeSettings = this.nodeSettings_;
        return nodeSettings == null ? NodeSettings.getDefaultInstance() : nodeSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNodeSettings(NodeSettings nodeSettings) {
        Objects.requireNonNull(nodeSettings);
        this.nodeSettings_ = nodeSettings;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNodeSettings(NodeSettings nodeSettings) {
        Objects.requireNonNull(nodeSettings);
        NodeSettings nodeSettings2 = this.nodeSettings_;
        if (nodeSettings2 != null && nodeSettings2 != NodeSettings.getDefaultInstance()) {
            this.nodeSettings_ = NodeSettings.newBuilder(this.nodeSettings_).mergeFrom(nodeSettings).buildPartial();
        } else {
            this.nodeSettings_ = nodeSettings;
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNodeSettings() {
        this.nodeSettings_ = null;
        this.bitField0_ &= -17;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasDotnetSettings() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public DotnetSettings getDotnetSettings() {
        DotnetSettings dotnetSettings = this.dotnetSettings_;
        return dotnetSettings == null ? DotnetSettings.getDefaultInstance() : dotnetSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDotnetSettings(DotnetSettings dotnetSettings) {
        Objects.requireNonNull(dotnetSettings);
        this.dotnetSettings_ = dotnetSettings;
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDotnetSettings(DotnetSettings dotnetSettings) {
        Objects.requireNonNull(dotnetSettings);
        DotnetSettings dotnetSettings2 = this.dotnetSettings_;
        if (dotnetSettings2 != null && dotnetSettings2 != DotnetSettings.getDefaultInstance()) {
            this.dotnetSettings_ = DotnetSettings.newBuilder(this.dotnetSettings_).mergeFrom(dotnetSettings).buildPartial();
        } else {
            this.dotnetSettings_ = dotnetSettings;
        }
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDotnetSettings() {
        this.dotnetSettings_ = null;
        this.bitField0_ &= -33;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasRubySettings() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public RubySettings getRubySettings() {
        RubySettings rubySettings = this.rubySettings_;
        return rubySettings == null ? RubySettings.getDefaultInstance() : rubySettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRubySettings(RubySettings rubySettings) {
        Objects.requireNonNull(rubySettings);
        this.rubySettings_ = rubySettings;
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRubySettings(RubySettings rubySettings) {
        Objects.requireNonNull(rubySettings);
        RubySettings rubySettings2 = this.rubySettings_;
        if (rubySettings2 != null && rubySettings2 != RubySettings.getDefaultInstance()) {
            this.rubySettings_ = RubySettings.newBuilder(this.rubySettings_).mergeFrom(rubySettings).buildPartial();
        } else {
            this.rubySettings_ = rubySettings;
        }
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRubySettings() {
        this.rubySettings_ = null;
        this.bitField0_ &= -65;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public boolean hasGoSettings() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.google.api.ClientLibrarySettingsOrBuilder
    public GoSettings getGoSettings() {
        GoSettings goSettings = this.goSettings_;
        return goSettings == null ? GoSettings.getDefaultInstance() : goSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGoSettings(GoSettings goSettings) {
        Objects.requireNonNull(goSettings);
        this.goSettings_ = goSettings;
        this.bitField0_ |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeGoSettings(GoSettings goSettings) {
        Objects.requireNonNull(goSettings);
        GoSettings goSettings2 = this.goSettings_;
        if (goSettings2 != null && goSettings2 != GoSettings.getDefaultInstance()) {
            this.goSettings_ = GoSettings.newBuilder(this.goSettings_).mergeFrom(goSettings).buildPartial();
        } else {
            this.goSettings_ = goSettings;
        }
        this.bitField0_ |= 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGoSettings() {
        this.goSettings_ = null;
        this.bitField0_ &= -129;
    }

    public static ClientLibrarySettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ClientLibrarySettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClientLibrarySettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClientLibrarySettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClientLibrarySettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClientLibrarySettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClientLibrarySettings parseFrom(InputStream inputStream) throws IOException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientLibrarySettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientLibrarySettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientLibrarySettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientLibrarySettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientLibrarySettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientLibrarySettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClientLibrarySettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientLibrarySettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ClientLibrarySettings clientLibrarySettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(clientLibrarySettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ClientLibrarySettings, Builder> implements ClientLibrarySettingsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ClientLibrarySettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public String getVersion() {
            return ((ClientLibrarySettings) this.instance).getVersion();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public ByteString getVersionBytes() {
            return ((ClientLibrarySettings) this.instance).getVersionBytes();
        }

        public Builder setVersion(String str) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setVersion(str);
            return this;
        }

        public Builder clearVersion() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearVersion();
            return this;
        }

        public Builder setVersionBytes(ByteString byteString) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setVersionBytes(byteString);
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public int getLaunchStageValue() {
            return ((ClientLibrarySettings) this.instance).getLaunchStageValue();
        }

        public Builder setLaunchStageValue(int i) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setLaunchStageValue(i);
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public LaunchStage getLaunchStage() {
            return ((ClientLibrarySettings) this.instance).getLaunchStage();
        }

        public Builder setLaunchStage(LaunchStage launchStage) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setLaunchStage(launchStage);
            return this;
        }

        public Builder clearLaunchStage() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearLaunchStage();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean getRestNumericEnums() {
            return ((ClientLibrarySettings) this.instance).getRestNumericEnums();
        }

        public Builder setRestNumericEnums(boolean z) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setRestNumericEnums(z);
            return this;
        }

        public Builder clearRestNumericEnums() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearRestNumericEnums();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasJavaSettings() {
            return ((ClientLibrarySettings) this.instance).hasJavaSettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public JavaSettings getJavaSettings() {
            return ((ClientLibrarySettings) this.instance).getJavaSettings();
        }

        public Builder setJavaSettings(JavaSettings javaSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setJavaSettings(javaSettings);
            return this;
        }

        public Builder setJavaSettings(JavaSettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setJavaSettings(builder.build());
            return this;
        }

        public Builder mergeJavaSettings(JavaSettings javaSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergeJavaSettings(javaSettings);
            return this;
        }

        public Builder clearJavaSettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearJavaSettings();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasCppSettings() {
            return ((ClientLibrarySettings) this.instance).hasCppSettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public CppSettings getCppSettings() {
            return ((ClientLibrarySettings) this.instance).getCppSettings();
        }

        public Builder setCppSettings(CppSettings cppSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setCppSettings(cppSettings);
            return this;
        }

        public Builder setCppSettings(CppSettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setCppSettings(builder.build());
            return this;
        }

        public Builder mergeCppSettings(CppSettings cppSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergeCppSettings(cppSettings);
            return this;
        }

        public Builder clearCppSettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearCppSettings();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasPhpSettings() {
            return ((ClientLibrarySettings) this.instance).hasPhpSettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public PhpSettings getPhpSettings() {
            return ((ClientLibrarySettings) this.instance).getPhpSettings();
        }

        public Builder setPhpSettings(PhpSettings phpSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setPhpSettings(phpSettings);
            return this;
        }

        public Builder setPhpSettings(PhpSettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setPhpSettings(builder.build());
            return this;
        }

        public Builder mergePhpSettings(PhpSettings phpSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergePhpSettings(phpSettings);
            return this;
        }

        public Builder clearPhpSettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearPhpSettings();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasPythonSettings() {
            return ((ClientLibrarySettings) this.instance).hasPythonSettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public PythonSettings getPythonSettings() {
            return ((ClientLibrarySettings) this.instance).getPythonSettings();
        }

        public Builder setPythonSettings(PythonSettings pythonSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setPythonSettings(pythonSettings);
            return this;
        }

        public Builder setPythonSettings(PythonSettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setPythonSettings(builder.build());
            return this;
        }

        public Builder mergePythonSettings(PythonSettings pythonSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergePythonSettings(pythonSettings);
            return this;
        }

        public Builder clearPythonSettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearPythonSettings();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasNodeSettings() {
            return ((ClientLibrarySettings) this.instance).hasNodeSettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public NodeSettings getNodeSettings() {
            return ((ClientLibrarySettings) this.instance).getNodeSettings();
        }

        public Builder setNodeSettings(NodeSettings nodeSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setNodeSettings(nodeSettings);
            return this;
        }

        public Builder setNodeSettings(NodeSettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setNodeSettings(builder.build());
            return this;
        }

        public Builder mergeNodeSettings(NodeSettings nodeSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergeNodeSettings(nodeSettings);
            return this;
        }

        public Builder clearNodeSettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearNodeSettings();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasDotnetSettings() {
            return ((ClientLibrarySettings) this.instance).hasDotnetSettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public DotnetSettings getDotnetSettings() {
            return ((ClientLibrarySettings) this.instance).getDotnetSettings();
        }

        public Builder setDotnetSettings(DotnetSettings dotnetSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setDotnetSettings(dotnetSettings);
            return this;
        }

        public Builder setDotnetSettings(DotnetSettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setDotnetSettings(builder.build());
            return this;
        }

        public Builder mergeDotnetSettings(DotnetSettings dotnetSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergeDotnetSettings(dotnetSettings);
            return this;
        }

        public Builder clearDotnetSettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearDotnetSettings();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasRubySettings() {
            return ((ClientLibrarySettings) this.instance).hasRubySettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public RubySettings getRubySettings() {
            return ((ClientLibrarySettings) this.instance).getRubySettings();
        }

        public Builder setRubySettings(RubySettings rubySettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setRubySettings(rubySettings);
            return this;
        }

        public Builder setRubySettings(RubySettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setRubySettings(builder.build());
            return this;
        }

        public Builder mergeRubySettings(RubySettings rubySettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergeRubySettings(rubySettings);
            return this;
        }

        public Builder clearRubySettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearRubySettings();
            return this;
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public boolean hasGoSettings() {
            return ((ClientLibrarySettings) this.instance).hasGoSettings();
        }

        @Override // com.google.api.ClientLibrarySettingsOrBuilder
        public GoSettings getGoSettings() {
            return ((ClientLibrarySettings) this.instance).getGoSettings();
        }

        public Builder setGoSettings(GoSettings goSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setGoSettings(goSettings);
            return this;
        }

        public Builder setGoSettings(GoSettings.Builder builder) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).setGoSettings(builder.build());
            return this;
        }

        public Builder mergeGoSettings(GoSettings goSettings) {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).mergeGoSettings(goSettings);
            return this;
        }

        public Builder clearGoSettings() {
            copyOnWrite();
            ((ClientLibrarySettings) this.instance).clearGoSettings();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.ClientLibrarySettings$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new ClientLibrarySettings();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0001\u001c\u000b\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u0007\u0015ဉ\u0000\u0016ဉ\u0001\u0017ဉ\u0002\u0018ဉ\u0003\u0019ဉ\u0004\u001aဉ\u0005\u001bဉ\u0006\u001cဉ\u0007", new Object[]{"bitField0_", "version_", "launchStage_", "restNumericEnums_", "javaSettings_", "cppSettings_", "phpSettings_", "pythonSettings_", "nodeSettings_", "dotnetSettings_", "rubySettings_", "goSettings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClientLibrarySettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClientLibrarySettings.class) {
                    defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                        PARSER = defaultInstanceBasedParser;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    static {
        ClientLibrarySettings clientLibrarySettings = new ClientLibrarySettings();
        DEFAULT_INSTANCE = clientLibrarySettings;
        GeneratedMessageLite.registerDefaultInstance(ClientLibrarySettings.class, clientLibrarySettings);
    }

    public static ClientLibrarySettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ClientLibrarySettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
