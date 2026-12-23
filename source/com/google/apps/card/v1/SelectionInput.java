package com.google.apps.card.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class SelectionInput extends GeneratedMessageLite<SelectionInput, Builder> implements SelectionInputOrBuilder {
    private static final SelectionInput DEFAULT_INSTANCE;
    public static final int EXTERNAL_DATA_SOURCE_FIELD_NUMBER = 8;
    public static final int ITEMS_FIELD_NUMBER = 4;
    public static final int LABEL_FIELD_NUMBER = 2;
    public static final int MULTI_SELECT_MAX_SELECTED_ITEMS_FIELD_NUMBER = 6;
    public static final int MULTI_SELECT_MIN_QUERY_LENGTH_FIELD_NUMBER = 7;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ON_CHANGE_ACTION_FIELD_NUMBER = 5;
    private static volatile Parser<SelectionInput> PARSER = null;
    public static final int PLATFORM_DATA_SOURCE_FIELD_NUMBER = 9;
    public static final int TYPE_FIELD_NUMBER = 3;
    private int bitField0_;
    private Object multiSelectDataSource_;
    private int multiSelectMaxSelectedItems_;
    private int multiSelectMinQueryLength_;
    private Action onChangeAction_;
    private int type_;
    private int multiSelectDataSourceCase_ = 0;
    private String name_ = "";
    private String label_ = "";
    private Internal.ProtobufList<SelectionItem> items_ = emptyProtobufList();

    public interface PlatformDataSourceOrBuilder extends MessageLiteOrBuilder {
        PlatformDataSource.CommonDataSource getCommonDataSource();

        int getCommonDataSourceValue();

        PlatformDataSource.DataSourceCase getDataSourceCase();

        boolean hasCommonDataSource();
    }

    public interface SelectionItemOrBuilder extends MessageLiteOrBuilder {
        String getBottomText();

        ByteString getBottomTextBytes();

        boolean getSelected();

        SelectionItem.StartIconCase getStartIconCase();

        String getStartIconUri();

        ByteString getStartIconUriBytes();

        String getText();

        ByteString getTextBytes();

        String getValue();

        ByteString getValueBytes();

        boolean hasStartIconUri();
    }

    private SelectionInput() {
    }

    public enum SelectionType implements Internal.EnumLite {
        CHECK_BOX(0),
        RADIO_BUTTON(1),
        SWITCH(2),
        DROPDOWN(3),
        MULTI_SELECT(4),
        UNRECOGNIZED(-1);

        public static final int CHECK_BOX_VALUE = 0;
        public static final int DROPDOWN_VALUE = 3;
        public static final int MULTI_SELECT_VALUE = 4;
        public static final int RADIO_BUTTON_VALUE = 1;
        public static final int SWITCH_VALUE = 2;
        private static final Internal.EnumLiteMap<SelectionType> internalValueMap = new Internal.EnumLiteMap<SelectionType>() { // from class: com.google.apps.card.v1.SelectionInput.SelectionType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SelectionType findValueByNumber(int i) {
                return SelectionType.forNumber(i);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                return Internal.throwCannotGetNumberOfUnrecognized();
            }
            return this.value;
        }

        @Deprecated
        public static SelectionType valueOf(int i) {
            return forNumber(i);
        }

        public static SelectionType forNumber(int i) {
            if (i == 0) {
                return CHECK_BOX;
            }
            if (i == 1) {
                return RADIO_BUTTON;
            }
            if (i == 2) {
                return SWITCH;
            }
            if (i == 3) {
                return DROPDOWN;
            }
            if (i != 4) {
                return null;
            }
            return MULTI_SELECT;
        }

        public static Internal.EnumLiteMap<SelectionType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return SelectionTypeVerifier.INSTANCE;
        }

        private static final class SelectionTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new SelectionTypeVerifier();

            private SelectionTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return SelectionType.forNumber(i) != null;
            }
        }

        SelectionType(int i) {
            this.value = i;
        }
    }

    public static final class SelectionItem extends GeneratedMessageLite<SelectionItem, Builder> implements SelectionItemOrBuilder {
        public static final int BOTTOM_TEXT_FIELD_NUMBER = 5;
        private static final SelectionItem DEFAULT_INSTANCE;
        private static volatile Parser<SelectionItem> PARSER = null;
        public static final int SELECTED_FIELD_NUMBER = 3;
        public static final int START_ICON_URI_FIELD_NUMBER = 4;
        public static final int TEXT_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 2;
        private boolean selected_;
        private Object startIcon_;
        private int startIconCase_ = 0;
        private String text_ = "";
        private String value_ = "";
        private String bottomText_ = "";

        private SelectionItem() {
        }

        public enum StartIconCase implements AbstractMessageLite.InternalOneOfEnum {
            START_ICON_URI(4),
            STARTICON_NOT_SET(0);

            private final int value;

            StartIconCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static StartIconCase valueOf(int i) {
                return forNumber(i);
            }

            public static StartIconCase forNumber(int i) {
                if (i == 0) {
                    return STARTICON_NOT_SET;
                }
                if (i != 4) {
                    return null;
                }
                return START_ICON_URI;
            }

            @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
            public int getNumber() {
                return this.value;
            }
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public StartIconCase getStartIconCase() {
            return StartIconCase.forNumber(this.startIconCase_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartIcon() {
            this.startIconCase_ = 0;
            this.startIcon_ = null;
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public String getText() {
            return this.text_;
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public ByteString getTextBytes() {
            return ByteString.copyFromUtf8(this.text_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setText(String str) {
            Objects.requireNonNull(str);
            this.text_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearText() {
            this.text_ = getDefaultInstance().getText();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTextBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.text_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public String getValue() {
            return this.value_;
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public ByteString getValueBytes() {
            return ByteString.copyFromUtf8(this.value_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(String str) {
            Objects.requireNonNull(str);
            this.value_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = getDefaultInstance().getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValueBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.value_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public boolean getSelected() {
            return this.selected_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSelected(boolean z) {
            this.selected_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSelected() {
            this.selected_ = false;
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public boolean hasStartIconUri() {
            return this.startIconCase_ == 4;
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public String getStartIconUri() {
            if (this.startIconCase_ == 4) {
                return (String) this.startIcon_;
            }
            return "";
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public ByteString getStartIconUriBytes() {
            String str;
            if (this.startIconCase_ != 4) {
                str = "";
            } else {
                str = (String) this.startIcon_;
            }
            return ByteString.copyFromUtf8(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartIconUri(String str) {
            Objects.requireNonNull(str);
            this.startIconCase_ = 4;
            this.startIcon_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartIconUri() {
            if (this.startIconCase_ == 4) {
                this.startIconCase_ = 0;
                this.startIcon_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartIconUriBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.startIcon_ = byteString.toStringUtf8();
            this.startIconCase_ = 4;
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public String getBottomText() {
            return this.bottomText_;
        }

        @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
        public ByteString getBottomTextBytes() {
            return ByteString.copyFromUtf8(this.bottomText_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBottomText(String str) {
            Objects.requireNonNull(str);
            this.bottomText_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBottomText() {
            this.bottomText_ = getDefaultInstance().getBottomText();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBottomTextBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.bottomText_ = byteString.toStringUtf8();
        }

        public static SelectionItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SelectionItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SelectionItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SelectionItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SelectionItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SelectionItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SelectionItem parseFrom(InputStream inputStream) throws IOException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SelectionItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SelectionItem parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SelectionItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SelectionItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SelectionItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SelectionItem parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SelectionItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SelectionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SelectionItem selectionItem) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(selectionItem);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SelectionItem, Builder> implements SelectionItemOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SelectionItem.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public StartIconCase getStartIconCase() {
                return ((SelectionItem) this.instance).getStartIconCase();
            }

            public Builder clearStartIcon() {
                copyOnWrite();
                ((SelectionItem) this.instance).clearStartIcon();
                return this;
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public String getText() {
                return ((SelectionItem) this.instance).getText();
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public ByteString getTextBytes() {
                return ((SelectionItem) this.instance).getTextBytes();
            }

            public Builder setText(String str) {
                copyOnWrite();
                ((SelectionItem) this.instance).setText(str);
                return this;
            }

            public Builder clearText() {
                copyOnWrite();
                ((SelectionItem) this.instance).clearText();
                return this;
            }

            public Builder setTextBytes(ByteString byteString) {
                copyOnWrite();
                ((SelectionItem) this.instance).setTextBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public String getValue() {
                return ((SelectionItem) this.instance).getValue();
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public ByteString getValueBytes() {
                return ((SelectionItem) this.instance).getValueBytes();
            }

            public Builder setValue(String str) {
                copyOnWrite();
                ((SelectionItem) this.instance).setValue(str);
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((SelectionItem) this.instance).clearValue();
                return this;
            }

            public Builder setValueBytes(ByteString byteString) {
                copyOnWrite();
                ((SelectionItem) this.instance).setValueBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public boolean getSelected() {
                return ((SelectionItem) this.instance).getSelected();
            }

            public Builder setSelected(boolean z) {
                copyOnWrite();
                ((SelectionItem) this.instance).setSelected(z);
                return this;
            }

            public Builder clearSelected() {
                copyOnWrite();
                ((SelectionItem) this.instance).clearSelected();
                return this;
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public boolean hasStartIconUri() {
                return ((SelectionItem) this.instance).hasStartIconUri();
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public String getStartIconUri() {
                return ((SelectionItem) this.instance).getStartIconUri();
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public ByteString getStartIconUriBytes() {
                return ((SelectionItem) this.instance).getStartIconUriBytes();
            }

            public Builder setStartIconUri(String str) {
                copyOnWrite();
                ((SelectionItem) this.instance).setStartIconUri(str);
                return this;
            }

            public Builder clearStartIconUri() {
                copyOnWrite();
                ((SelectionItem) this.instance).clearStartIconUri();
                return this;
            }

            public Builder setStartIconUriBytes(ByteString byteString) {
                copyOnWrite();
                ((SelectionItem) this.instance).setStartIconUriBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public String getBottomText() {
                return ((SelectionItem) this.instance).getBottomText();
            }

            @Override // com.google.apps.card.v1.SelectionInput.SelectionItemOrBuilder
            public ByteString getBottomTextBytes() {
                return ((SelectionItem) this.instance).getBottomTextBytes();
            }

            public Builder setBottomText(String str) {
                copyOnWrite();
                ((SelectionItem) this.instance).setBottomText(str);
                return this;
            }

            public Builder clearBottomText() {
                copyOnWrite();
                ((SelectionItem) this.instance).clearBottomText();
                return this;
            }

            public Builder setBottomTextBytes(ByteString byteString) {
                copyOnWrite();
                ((SelectionItem) this.instance).setBottomTextBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i) {
                case 1:
                    return new SelectionItem();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ȼ\u0000\u0005Ȉ", new Object[]{"startIcon_", "startIconCase_", "text_", "value_", "selected_", "bottomText_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SelectionItem> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SelectionItem.class) {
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
            SelectionItem selectionItem = new SelectionItem();
            DEFAULT_INSTANCE = selectionItem;
            GeneratedMessageLite.registerDefaultInstance(SelectionItem.class, selectionItem);
        }

        public static SelectionItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SelectionItem> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.SelectionInput$1, reason: invalid class name */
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

    public static final class PlatformDataSource extends GeneratedMessageLite<PlatformDataSource, Builder> implements PlatformDataSourceOrBuilder {
        public static final int COMMON_DATA_SOURCE_FIELD_NUMBER = 1;
        private static final PlatformDataSource DEFAULT_INSTANCE;
        private static volatile Parser<PlatformDataSource> PARSER;
        private int dataSourceCase_ = 0;
        private Object dataSource_;

        private PlatformDataSource() {
        }

        public enum CommonDataSource implements Internal.EnumLite {
            UNKNOWN(0),
            USER(1),
            UNRECOGNIZED(-1);

            public static final int UNKNOWN_VALUE = 0;
            public static final int USER_VALUE = 1;
            private static final Internal.EnumLiteMap<CommonDataSource> internalValueMap = new Internal.EnumLiteMap<CommonDataSource>() { // from class: com.google.apps.card.v1.SelectionInput.PlatformDataSource.CommonDataSource.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public CommonDataSource findValueByNumber(int i) {
                    return CommonDataSource.forNumber(i);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    return Internal.throwCannotGetNumberOfUnrecognized();
                }
                return this.value;
            }

            @Deprecated
            public static CommonDataSource valueOf(int i) {
                return forNumber(i);
            }

            public static CommonDataSource forNumber(int i) {
                if (i == 0) {
                    return UNKNOWN;
                }
                if (i != 1) {
                    return null;
                }
                return USER;
            }

            public static Internal.EnumLiteMap<CommonDataSource> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return CommonDataSourceVerifier.INSTANCE;
            }

            private static final class CommonDataSourceVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new CommonDataSourceVerifier();

                private CommonDataSourceVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i) {
                    return CommonDataSource.forNumber(i) != null;
                }
            }

            CommonDataSource(int i) {
                this.value = i;
            }
        }

        public enum DataSourceCase implements AbstractMessageLite.InternalOneOfEnum {
            COMMON_DATA_SOURCE(1),
            DATASOURCE_NOT_SET(0);

            private final int value;

            DataSourceCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static DataSourceCase valueOf(int i) {
                return forNumber(i);
            }

            public static DataSourceCase forNumber(int i) {
                if (i == 0) {
                    return DATASOURCE_NOT_SET;
                }
                if (i != 1) {
                    return null;
                }
                return COMMON_DATA_SOURCE;
            }

            @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
            public int getNumber() {
                return this.value;
            }
        }

        @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
        public DataSourceCase getDataSourceCase() {
            return DataSourceCase.forNumber(this.dataSourceCase_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataSource() {
            this.dataSourceCase_ = 0;
            this.dataSource_ = null;
        }

        @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
        public boolean hasCommonDataSource() {
            return this.dataSourceCase_ == 1;
        }

        @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
        public int getCommonDataSourceValue() {
            if (this.dataSourceCase_ == 1) {
                return ((Integer) this.dataSource_).intValue();
            }
            return 0;
        }

        @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
        public CommonDataSource getCommonDataSource() {
            if (this.dataSourceCase_ == 1) {
                CommonDataSource commonDataSourceForNumber = CommonDataSource.forNumber(((Integer) this.dataSource_).intValue());
                return commonDataSourceForNumber == null ? CommonDataSource.UNRECOGNIZED : commonDataSourceForNumber;
            }
            return CommonDataSource.UNKNOWN;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommonDataSourceValue(int i) {
            this.dataSourceCase_ = 1;
            this.dataSource_ = Integer.valueOf(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommonDataSource(CommonDataSource commonDataSource) {
            this.dataSource_ = Integer.valueOf(commonDataSource.getNumber());
            this.dataSourceCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCommonDataSource() {
            if (this.dataSourceCase_ == 1) {
                this.dataSourceCase_ = 0;
                this.dataSource_ = null;
            }
        }

        public static PlatformDataSource parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PlatformDataSource parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PlatformDataSource parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PlatformDataSource parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PlatformDataSource parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PlatformDataSource parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PlatformDataSource parseFrom(InputStream inputStream) throws IOException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlatformDataSource parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlatformDataSource parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PlatformDataSource) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlatformDataSource parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlatformDataSource) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlatformDataSource parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PlatformDataSource parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlatformDataSource) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PlatformDataSource platformDataSource) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(platformDataSource);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<PlatformDataSource, Builder> implements PlatformDataSourceOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PlatformDataSource.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
            public DataSourceCase getDataSourceCase() {
                return ((PlatformDataSource) this.instance).getDataSourceCase();
            }

            public Builder clearDataSource() {
                copyOnWrite();
                ((PlatformDataSource) this.instance).clearDataSource();
                return this;
            }

            @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
            public boolean hasCommonDataSource() {
                return ((PlatformDataSource) this.instance).hasCommonDataSource();
            }

            @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
            public int getCommonDataSourceValue() {
                return ((PlatformDataSource) this.instance).getCommonDataSourceValue();
            }

            public Builder setCommonDataSourceValue(int i) {
                copyOnWrite();
                ((PlatformDataSource) this.instance).setCommonDataSourceValue(i);
                return this;
            }

            @Override // com.google.apps.card.v1.SelectionInput.PlatformDataSourceOrBuilder
            public CommonDataSource getCommonDataSource() {
                return ((PlatformDataSource) this.instance).getCommonDataSource();
            }

            public Builder setCommonDataSource(CommonDataSource commonDataSource) {
                copyOnWrite();
                ((PlatformDataSource) this.instance).setCommonDataSource(commonDataSource);
                return this;
            }

            public Builder clearCommonDataSource() {
                copyOnWrite();
                ((PlatformDataSource) this.instance).clearCommonDataSource();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i) {
                case 1:
                    return new PlatformDataSource();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001?\u0000", new Object[]{"dataSource_", "dataSourceCase_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlatformDataSource> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PlatformDataSource.class) {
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
            PlatformDataSource platformDataSource = new PlatformDataSource();
            DEFAULT_INSTANCE = platformDataSource;
            GeneratedMessageLite.registerDefaultInstance(PlatformDataSource.class, platformDataSource);
        }

        public static PlatformDataSource getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PlatformDataSource> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    public enum MultiSelectDataSourceCase implements AbstractMessageLite.InternalOneOfEnum {
        EXTERNAL_DATA_SOURCE(8),
        PLATFORM_DATA_SOURCE(9),
        MULTISELECTDATASOURCE_NOT_SET(0);

        private final int value;

        MultiSelectDataSourceCase(int i) {
            this.value = i;
        }

        @Deprecated
        public static MultiSelectDataSourceCase valueOf(int i) {
            return forNumber(i);
        }

        public static MultiSelectDataSourceCase forNumber(int i) {
            if (i == 0) {
                return MULTISELECTDATASOURCE_NOT_SET;
            }
            if (i == 8) {
                return EXTERNAL_DATA_SOURCE;
            }
            if (i != 9) {
                return null;
            }
            return PLATFORM_DATA_SOURCE;
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public MultiSelectDataSourceCase getMultiSelectDataSourceCase() {
        return MultiSelectDataSourceCase.forNumber(this.multiSelectDataSourceCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMultiSelectDataSource() {
        this.multiSelectDataSourceCase_ = 0;
        this.multiSelectDataSource_ = null;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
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

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public String getLabel() {
        return this.label_;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public ByteString getLabelBytes() {
        return ByteString.copyFromUtf8(this.label_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabel(String str) {
        Objects.requireNonNull(str);
        this.label_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLabel() {
        this.label_ = getDefaultInstance().getLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabelBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.label_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public SelectionType getType() {
        SelectionType selectionTypeForNumber = SelectionType.forNumber(this.type_);
        return selectionTypeForNumber == null ? SelectionType.UNRECOGNIZED : selectionTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(SelectionType selectionType) {
        this.type_ = selectionType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public List<SelectionItem> getItemsList() {
        return this.items_;
    }

    public List<? extends SelectionItemOrBuilder> getItemsOrBuilderList() {
        return this.items_;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public int getItemsCount() {
        return this.items_.size();
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public SelectionItem getItems(int i) {
        return this.items_.get(i);
    }

    public SelectionItemOrBuilder getItemsOrBuilder(int i) {
        return this.items_.get(i);
    }

    private void ensureItemsIsMutable() {
        Internal.ProtobufList<SelectionItem> protobufList = this.items_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItems(int i, SelectionItem selectionItem) {
        Objects.requireNonNull(selectionItem);
        ensureItemsIsMutable();
        this.items_.set(i, selectionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(SelectionItem selectionItem) {
        Objects.requireNonNull(selectionItem);
        ensureItemsIsMutable();
        this.items_.add(selectionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(int i, SelectionItem selectionItem) {
        Objects.requireNonNull(selectionItem);
        ensureItemsIsMutable();
        this.items_.add(i, selectionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllItems(Iterable<? extends SelectionItem> iterable) {
        ensureItemsIsMutable();
        AbstractMessageLite.addAll(iterable, this.items_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearItems() {
        this.items_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeItems(int i) {
        ensureItemsIsMutable();
        this.items_.remove(i);
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public boolean hasOnChangeAction() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public Action getOnChangeAction() {
        Action action = this.onChangeAction_;
        return action == null ? Action.getDefaultInstance() : action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnChangeAction(Action action) {
        Objects.requireNonNull(action);
        this.onChangeAction_ = action;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOnChangeAction(Action action) {
        Objects.requireNonNull(action);
        Action action2 = this.onChangeAction_;
        if (action2 != null && action2 != Action.getDefaultInstance()) {
            this.onChangeAction_ = Action.newBuilder(this.onChangeAction_).mergeFrom(action).buildPartial();
        } else {
            this.onChangeAction_ = action;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnChangeAction() {
        this.onChangeAction_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public boolean hasMultiSelectMaxSelectedItems() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public int getMultiSelectMaxSelectedItems() {
        return this.multiSelectMaxSelectedItems_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMultiSelectMaxSelectedItems(int i) {
        this.bitField0_ |= 2;
        this.multiSelectMaxSelectedItems_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMultiSelectMaxSelectedItems() {
        this.bitField0_ &= -3;
        this.multiSelectMaxSelectedItems_ = 0;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public int getMultiSelectMinQueryLength() {
        return this.multiSelectMinQueryLength_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMultiSelectMinQueryLength(int i) {
        this.multiSelectMinQueryLength_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMultiSelectMinQueryLength() {
        this.multiSelectMinQueryLength_ = 0;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public boolean hasExternalDataSource() {
        return this.multiSelectDataSourceCase_ == 8;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public Action getExternalDataSource() {
        if (this.multiSelectDataSourceCase_ == 8) {
            return (Action) this.multiSelectDataSource_;
        }
        return Action.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExternalDataSource(Action action) {
        Objects.requireNonNull(action);
        this.multiSelectDataSource_ = action;
        this.multiSelectDataSourceCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeExternalDataSource(Action action) {
        Objects.requireNonNull(action);
        if (this.multiSelectDataSourceCase_ == 8 && this.multiSelectDataSource_ != Action.getDefaultInstance()) {
            this.multiSelectDataSource_ = Action.newBuilder((Action) this.multiSelectDataSource_).mergeFrom(action).buildPartial();
        } else {
            this.multiSelectDataSource_ = action;
        }
        this.multiSelectDataSourceCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExternalDataSource() {
        if (this.multiSelectDataSourceCase_ == 8) {
            this.multiSelectDataSourceCase_ = 0;
            this.multiSelectDataSource_ = null;
        }
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public boolean hasPlatformDataSource() {
        return this.multiSelectDataSourceCase_ == 9;
    }

    @Override // com.google.apps.card.v1.SelectionInputOrBuilder
    public PlatformDataSource getPlatformDataSource() {
        if (this.multiSelectDataSourceCase_ == 9) {
            return (PlatformDataSource) this.multiSelectDataSource_;
        }
        return PlatformDataSource.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlatformDataSource(PlatformDataSource platformDataSource) {
        Objects.requireNonNull(platformDataSource);
        this.multiSelectDataSource_ = platformDataSource;
        this.multiSelectDataSourceCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePlatformDataSource(PlatformDataSource platformDataSource) {
        Objects.requireNonNull(platformDataSource);
        if (this.multiSelectDataSourceCase_ == 9 && this.multiSelectDataSource_ != PlatformDataSource.getDefaultInstance()) {
            this.multiSelectDataSource_ = PlatformDataSource.newBuilder((PlatformDataSource) this.multiSelectDataSource_).mergeFrom(platformDataSource).buildPartial();
        } else {
            this.multiSelectDataSource_ = platformDataSource;
        }
        this.multiSelectDataSourceCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlatformDataSource() {
        if (this.multiSelectDataSourceCase_ == 9) {
            this.multiSelectDataSourceCase_ = 0;
            this.multiSelectDataSource_ = null;
        }
    }

    public static SelectionInput parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static SelectionInput parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SelectionInput parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SelectionInput parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SelectionInput parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SelectionInput parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SelectionInput parseFrom(InputStream inputStream) throws IOException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SelectionInput parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SelectionInput parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SelectionInput) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SelectionInput parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SelectionInput) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SelectionInput parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SelectionInput parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SelectionInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(SelectionInput selectionInput) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(selectionInput);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<SelectionInput, Builder> implements SelectionInputOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(SelectionInput.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public MultiSelectDataSourceCase getMultiSelectDataSourceCase() {
            return ((SelectionInput) this.instance).getMultiSelectDataSourceCase();
        }

        public Builder clearMultiSelectDataSource() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearMultiSelectDataSource();
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public String getName() {
            return ((SelectionInput) this.instance).getName();
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public ByteString getNameBytes() {
            return ((SelectionInput) this.instance).getNameBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((SelectionInput) this.instance).setName(str);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearName();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((SelectionInput) this.instance).setNameBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public String getLabel() {
            return ((SelectionInput) this.instance).getLabel();
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public ByteString getLabelBytes() {
            return ((SelectionInput) this.instance).getLabelBytes();
        }

        public Builder setLabel(String str) {
            copyOnWrite();
            ((SelectionInput) this.instance).setLabel(str);
            return this;
        }

        public Builder clearLabel() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearLabel();
            return this;
        }

        public Builder setLabelBytes(ByteString byteString) {
            copyOnWrite();
            ((SelectionInput) this.instance).setLabelBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public int getTypeValue() {
            return ((SelectionInput) this.instance).getTypeValue();
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((SelectionInput) this.instance).setTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public SelectionType getType() {
            return ((SelectionInput) this.instance).getType();
        }

        public Builder setType(SelectionType selectionType) {
            copyOnWrite();
            ((SelectionInput) this.instance).setType(selectionType);
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearType();
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public List<SelectionItem> getItemsList() {
            return Collections.unmodifiableList(((SelectionInput) this.instance).getItemsList());
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public int getItemsCount() {
            return ((SelectionInput) this.instance).getItemsCount();
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public SelectionItem getItems(int i) {
            return ((SelectionInput) this.instance).getItems(i);
        }

        public Builder setItems(int i, SelectionItem selectionItem) {
            copyOnWrite();
            ((SelectionInput) this.instance).setItems(i, selectionItem);
            return this;
        }

        public Builder setItems(int i, SelectionItem.Builder builder) {
            copyOnWrite();
            ((SelectionInput) this.instance).setItems(i, builder.build());
            return this;
        }

        public Builder addItems(SelectionItem selectionItem) {
            copyOnWrite();
            ((SelectionInput) this.instance).addItems(selectionItem);
            return this;
        }

        public Builder addItems(int i, SelectionItem selectionItem) {
            copyOnWrite();
            ((SelectionInput) this.instance).addItems(i, selectionItem);
            return this;
        }

        public Builder addItems(SelectionItem.Builder builder) {
            copyOnWrite();
            ((SelectionInput) this.instance).addItems(builder.build());
            return this;
        }

        public Builder addItems(int i, SelectionItem.Builder builder) {
            copyOnWrite();
            ((SelectionInput) this.instance).addItems(i, builder.build());
            return this;
        }

        public Builder addAllItems(Iterable<? extends SelectionItem> iterable) {
            copyOnWrite();
            ((SelectionInput) this.instance).addAllItems(iterable);
            return this;
        }

        public Builder clearItems() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearItems();
            return this;
        }

        public Builder removeItems(int i) {
            copyOnWrite();
            ((SelectionInput) this.instance).removeItems(i);
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public boolean hasOnChangeAction() {
            return ((SelectionInput) this.instance).hasOnChangeAction();
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public Action getOnChangeAction() {
            return ((SelectionInput) this.instance).getOnChangeAction();
        }

        public Builder setOnChangeAction(Action action) {
            copyOnWrite();
            ((SelectionInput) this.instance).setOnChangeAction(action);
            return this;
        }

        public Builder setOnChangeAction(Action.Builder builder) {
            copyOnWrite();
            ((SelectionInput) this.instance).setOnChangeAction(builder.build());
            return this;
        }

        public Builder mergeOnChangeAction(Action action) {
            copyOnWrite();
            ((SelectionInput) this.instance).mergeOnChangeAction(action);
            return this;
        }

        public Builder clearOnChangeAction() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearOnChangeAction();
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public boolean hasMultiSelectMaxSelectedItems() {
            return ((SelectionInput) this.instance).hasMultiSelectMaxSelectedItems();
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public int getMultiSelectMaxSelectedItems() {
            return ((SelectionInput) this.instance).getMultiSelectMaxSelectedItems();
        }

        public Builder setMultiSelectMaxSelectedItems(int i) {
            copyOnWrite();
            ((SelectionInput) this.instance).setMultiSelectMaxSelectedItems(i);
            return this;
        }

        public Builder clearMultiSelectMaxSelectedItems() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearMultiSelectMaxSelectedItems();
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public int getMultiSelectMinQueryLength() {
            return ((SelectionInput) this.instance).getMultiSelectMinQueryLength();
        }

        public Builder setMultiSelectMinQueryLength(int i) {
            copyOnWrite();
            ((SelectionInput) this.instance).setMultiSelectMinQueryLength(i);
            return this;
        }

        public Builder clearMultiSelectMinQueryLength() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearMultiSelectMinQueryLength();
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public boolean hasExternalDataSource() {
            return ((SelectionInput) this.instance).hasExternalDataSource();
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public Action getExternalDataSource() {
            return ((SelectionInput) this.instance).getExternalDataSource();
        }

        public Builder setExternalDataSource(Action action) {
            copyOnWrite();
            ((SelectionInput) this.instance).setExternalDataSource(action);
            return this;
        }

        public Builder setExternalDataSource(Action.Builder builder) {
            copyOnWrite();
            ((SelectionInput) this.instance).setExternalDataSource(builder.build());
            return this;
        }

        public Builder mergeExternalDataSource(Action action) {
            copyOnWrite();
            ((SelectionInput) this.instance).mergeExternalDataSource(action);
            return this;
        }

        public Builder clearExternalDataSource() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearExternalDataSource();
            return this;
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public boolean hasPlatformDataSource() {
            return ((SelectionInput) this.instance).hasPlatformDataSource();
        }

        @Override // com.google.apps.card.v1.SelectionInputOrBuilder
        public PlatformDataSource getPlatformDataSource() {
            return ((SelectionInput) this.instance).getPlatformDataSource();
        }

        public Builder setPlatformDataSource(PlatformDataSource platformDataSource) {
            copyOnWrite();
            ((SelectionInput) this.instance).setPlatformDataSource(platformDataSource);
            return this;
        }

        public Builder setPlatformDataSource(PlatformDataSource.Builder builder) {
            copyOnWrite();
            ((SelectionInput) this.instance).setPlatformDataSource(builder.build());
            return this;
        }

        public Builder mergePlatformDataSource(PlatformDataSource platformDataSource) {
            copyOnWrite();
            ((SelectionInput) this.instance).mergePlatformDataSource(platformDataSource);
            return this;
        }

        public Builder clearPlatformDataSource() {
            copyOnWrite();
            ((SelectionInput) this.instance).clearPlatformDataSource();
            return this;
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new SelectionInput();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0001\u0001\u0001\t\t\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004\u001b\u0005ဉ\u0000\u0006င\u0001\u0007\u0004\b<\u0000\t<\u0000", new Object[]{"multiSelectDataSource_", "multiSelectDataSourceCase_", "bitField0_", "name_", "label_", "type_", "items_", SelectionItem.class, "onChangeAction_", "multiSelectMaxSelectedItems_", "multiSelectMinQueryLength_", Action.class, PlatformDataSource.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SelectionInput> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SelectionInput.class) {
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
        SelectionInput selectionInput = new SelectionInput();
        DEFAULT_INSTANCE = selectionInput;
        GeneratedMessageLite.registerDefaultInstance(SelectionInput.class, selectionInput);
    }

    public static SelectionInput getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SelectionInput> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
