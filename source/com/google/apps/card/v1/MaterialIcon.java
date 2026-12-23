package com.google.apps.card.v1;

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

/* JADX INFO: loaded from: classes5.dex */
public final class MaterialIcon extends GeneratedMessageLite<MaterialIcon, Builder> implements MaterialIconOrBuilder {
    private static final MaterialIcon DEFAULT_INSTANCE;
    public static final int FILL_FIELD_NUMBER = 2;
    public static final int GRADE_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<MaterialIcon> PARSER = null;
    public static final int WEIGHT_FIELD_NUMBER = 3;
    private boolean fill_;
    private int grade_;
    private String name_ = "";
    private int weight_;

    private MaterialIcon() {
    }

    @Override // com.google.apps.card.v1.MaterialIconOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.google.apps.card.v1.MaterialIconOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        Objects.requireNonNull(str);
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.MaterialIconOrBuilder
    public boolean getFill() {
        return this.fill_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFill(boolean z) {
        this.fill_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFill() {
        this.fill_ = false;
    }

    @Override // com.google.apps.card.v1.MaterialIconOrBuilder
    public int getWeight() {
        return this.weight_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeight(int i) {
        this.weight_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeight() {
        this.weight_ = 0;
    }

    @Override // com.google.apps.card.v1.MaterialIconOrBuilder
    public int getGrade() {
        return this.grade_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrade(int i) {
        this.grade_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGrade() {
        this.grade_ = 0;
    }

    public static MaterialIcon parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static MaterialIcon parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MaterialIcon parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static MaterialIcon parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MaterialIcon parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MaterialIcon parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MaterialIcon parseFrom(InputStream inputStream) throws IOException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MaterialIcon parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MaterialIcon parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MaterialIcon) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MaterialIcon parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MaterialIcon) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MaterialIcon parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MaterialIcon parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MaterialIcon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(MaterialIcon materialIcon) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(materialIcon);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<MaterialIcon, Builder> implements MaterialIconOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(MaterialIcon.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.MaterialIconOrBuilder
        public String getName() {
            return ((MaterialIcon) this.instance).getName();
        }

        @Override // com.google.apps.card.v1.MaterialIconOrBuilder
        public ByteString getNameBytes() {
            return ((MaterialIcon) this.instance).getNameBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((MaterialIcon) this.instance).setName(str);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((MaterialIcon) this.instance).clearName();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((MaterialIcon) this.instance).setNameBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.MaterialIconOrBuilder
        public boolean getFill() {
            return ((MaterialIcon) this.instance).getFill();
        }

        public Builder setFill(boolean z) {
            copyOnWrite();
            ((MaterialIcon) this.instance).setFill(z);
            return this;
        }

        public Builder clearFill() {
            copyOnWrite();
            ((MaterialIcon) this.instance).clearFill();
            return this;
        }

        @Override // com.google.apps.card.v1.MaterialIconOrBuilder
        public int getWeight() {
            return ((MaterialIcon) this.instance).getWeight();
        }

        public Builder setWeight(int i) {
            copyOnWrite();
            ((MaterialIcon) this.instance).setWeight(i);
            return this;
        }

        public Builder clearWeight() {
            copyOnWrite();
            ((MaterialIcon) this.instance).clearWeight();
            return this;
        }

        @Override // com.google.apps.card.v1.MaterialIconOrBuilder
        public int getGrade() {
            return ((MaterialIcon) this.instance).getGrade();
        }

        public Builder setGrade(int i) {
            copyOnWrite();
            ((MaterialIcon) this.instance).setGrade(i);
            return this;
        }

        public Builder clearGrade() {
            copyOnWrite();
            ((MaterialIcon) this.instance).clearGrade();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.MaterialIcon$1, reason: invalid class name */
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
                return new MaterialIcon();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0007\u0003\u0004\u0004\u0004", new Object[]{"name_", "fill_", "weight_", "grade_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MaterialIcon> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MaterialIcon.class) {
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
        MaterialIcon materialIcon = new MaterialIcon();
        DEFAULT_INSTANCE = materialIcon;
        GeneratedMessageLite.registerDefaultInstance(MaterialIcon.class, materialIcon);
    }

    public static MaterialIcon getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<MaterialIcon> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
