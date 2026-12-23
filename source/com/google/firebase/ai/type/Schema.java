package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.LinkHeader;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Schema.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00056789:BË\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017J\r\u00100\u001a\u000201H\u0000¢\u0006\u0002\b2J\r\u00103\u001a\u000204H\u0000¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010)\u001a\u0004\b*\u0010(R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010-\u001a\u0004\b.\u0010,R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 ¨\u0006;"}, d2 = {"Lcom/google/firebase/ai/type/Schema;", "", "type", "", "description", "format", "nullable", "", "enum", "", "properties", "", "required", "items", LinkHeader.Parameters.Title, "minItems", "", "maxItems", "minimum", "", "maximum", "anyOf", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getDescription", "getFormat", "getNullable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnum", "()Ljava/util/List;", "getProperties", "()Ljava/util/Map;", "getRequired", "getItems", "()Lcom/google/firebase/ai/type/Schema;", "getTitle", "getMinItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxItems", "getMinimum", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaximum", "getAnyOf", "toInternalOpenApi", "Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "toInternalOpenApi$com_google_firebase_ai_logic_firebase_ai", "toInternalJson", "Lcom/google/firebase/ai/type/Schema$InternalJson;", "toInternalJson$com_google_firebase_ai_logic_firebase_ai", "Companion", "InternalOpenAPI", "InternalJson", "InternalJsonNonNull", "InternalJsonNullable", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Schema {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Schema> anyOf;
    private final String description;
    private final List<String> enum;
    private final String format;
    private final Schema items;
    private final Integer maxItems;
    private final Double maximum;
    private final Integer minItems;
    private final Double minimum;
    private final Boolean nullable;
    private final Map<String, Schema> properties;
    private final List<String> required;
    private final String title;
    private final String type;

    @JvmStatic
    public static final Schema anyOf(List<Schema> list) {
        return INSTANCE.anyOf(list);
    }

    @JvmStatic
    public static final Schema array(Schema schema) {
        return INSTANCE.array(schema);
    }

    @JvmStatic
    public static final Schema array(Schema schema, String str) {
        return INSTANCE.array(schema, str);
    }

    @JvmStatic
    public static final Schema array(Schema schema, String str, boolean z) {
        return INSTANCE.array(schema, str, z);
    }

    @JvmStatic
    public static final Schema array(Schema schema, String str, boolean z, String str2) {
        return INSTANCE.array(schema, str, z, str2);
    }

    @JvmStatic
    public static final Schema array(Schema schema, String str, boolean z, String str2, Integer num) {
        return INSTANCE.array(schema, str, z, str2, num);
    }

    @JvmStatic
    public static final Schema array(Schema schema, String str, boolean z, String str2, Integer num, Integer num2) {
        return INSTANCE.array(schema, str, z, str2, num, num2);
    }

    @JvmStatic
    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    public static final Schema m8989boolean() {
        return INSTANCE.m8993boolean();
    }

    @JvmStatic
    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    public static final Schema m8990boolean(String str) {
        return INSTANCE.m8994boolean(str);
    }

    @JvmStatic
    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    public static final Schema m8991boolean(String str, boolean z) {
        return INSTANCE.m8995boolean(str, z);
    }

    @JvmStatic
    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    public static final Schema m8992boolean(String str, boolean z, String str2) {
        return INSTANCE.m8996boolean(str, z, str2);
    }

    @JvmStatic
    public static final Schema enumeration(List<String> list) {
        return INSTANCE.enumeration(list);
    }

    @JvmStatic
    public static final Schema enumeration(List<String> list, String str) {
        return INSTANCE.enumeration(list, str);
    }

    @JvmStatic
    public static final Schema enumeration(List<String> list, String str, boolean z) {
        return INSTANCE.enumeration(list, str, z);
    }

    @JvmStatic
    public static final Schema enumeration(List<String> list, String str, boolean z, String str2) {
        return INSTANCE.enumeration(list, str, z, str2);
    }

    @JvmStatic
    public static final Schema numDouble() {
        return INSTANCE.numDouble();
    }

    @JvmStatic
    public static final Schema numDouble(String str) {
        return INSTANCE.numDouble(str);
    }

    @JvmStatic
    public static final Schema numDouble(String str, boolean z) {
        return INSTANCE.numDouble(str, z);
    }

    @JvmStatic
    public static final Schema numDouble(String str, boolean z, String str2) {
        return INSTANCE.numDouble(str, z, str2);
    }

    @JvmStatic
    public static final Schema numDouble(String str, boolean z, String str2, Double d) {
        return INSTANCE.numDouble(str, z, str2, d);
    }

    @JvmStatic
    public static final Schema numDouble(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numDouble(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final Schema numFloat() {
        return INSTANCE.numFloat();
    }

    @JvmStatic
    public static final Schema numFloat(String str) {
        return INSTANCE.numFloat(str);
    }

    @JvmStatic
    public static final Schema numFloat(String str, boolean z) {
        return INSTANCE.numFloat(str, z);
    }

    @JvmStatic
    public static final Schema numFloat(String str, boolean z, String str2) {
        return INSTANCE.numFloat(str, z, str2);
    }

    @JvmStatic
    public static final Schema numFloat(String str, boolean z, String str2, Double d) {
        return INSTANCE.numFloat(str, z, str2, d);
    }

    @JvmStatic
    public static final Schema numFloat(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numFloat(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final Schema numInt() {
        return INSTANCE.numInt();
    }

    @JvmStatic
    public static final Schema numInt(String str) {
        return INSTANCE.numInt(str);
    }

    @JvmStatic
    public static final Schema numInt(String str, boolean z) {
        return INSTANCE.numInt(str, z);
    }

    @JvmStatic
    public static final Schema numInt(String str, boolean z, String str2) {
        return INSTANCE.numInt(str, z, str2);
    }

    @JvmStatic
    public static final Schema numInt(String str, boolean z, String str2, Double d) {
        return INSTANCE.numInt(str, z, str2, d);
    }

    @JvmStatic
    public static final Schema numInt(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numInt(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final Schema numLong() {
        return INSTANCE.numLong();
    }

    @JvmStatic
    public static final Schema numLong(String str) {
        return INSTANCE.numLong(str);
    }

    @JvmStatic
    public static final Schema numLong(String str, boolean z) {
        return INSTANCE.numLong(str, z);
    }

    @JvmStatic
    public static final Schema numLong(String str, boolean z, String str2) {
        return INSTANCE.numLong(str, z, str2);
    }

    @JvmStatic
    public static final Schema numLong(String str, boolean z, String str2, Double d) {
        return INSTANCE.numLong(str, z, str2, d);
    }

    @JvmStatic
    public static final Schema numLong(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numLong(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final Schema obj(Map<String, Schema> map) {
        return INSTANCE.obj(map);
    }

    @JvmStatic
    public static final Schema obj(Map<String, Schema> map, List<String> list) {
        return INSTANCE.obj(map, list);
    }

    @JvmStatic
    public static final Schema obj(Map<String, Schema> map, List<String> list, String str) {
        return INSTANCE.obj(map, list, str);
    }

    @JvmStatic
    public static final Schema obj(Map<String, Schema> map, List<String> list, String str, boolean z) {
        return INSTANCE.obj(map, list, str, z);
    }

    @JvmStatic
    public static final Schema obj(Map<String, Schema> map, List<String> list, String str, boolean z, String str2) {
        return INSTANCE.obj(map, list, str, z, str2);
    }

    @JvmStatic
    public static final Schema str() {
        return INSTANCE.str();
    }

    @JvmStatic
    public static final Schema str(String str) {
        return INSTANCE.str(str);
    }

    @JvmStatic
    public static final Schema str(String str, boolean z) {
        return INSTANCE.str(str, z);
    }

    @JvmStatic
    public static final Schema str(String str, boolean z, StringFormat stringFormat) {
        return INSTANCE.str(str, z, stringFormat);
    }

    @JvmStatic
    public static final Schema str(String str, boolean z, StringFormat stringFormat, String str2) {
        return INSTANCE.str(str, z, stringFormat, str2);
    }

    public Schema(String type, String str, String str2, Boolean bool, List<String> list, Map<String, Schema> map, List<String> list2, Schema schema, String str3, Integer num, Integer num2, Double d, Double d2, List<Schema> list3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.description = str;
        this.format = str2;
        this.nullable = bool;
        this.enum = list;
        this.properties = map;
        this.required = list2;
        this.items = schema;
        this.title = str3;
        this.minItems = num;
        this.maxItems = num2;
        this.minimum = d;
        this.maximum = d2;
        this.anyOf = list3;
    }

    public /* synthetic */ Schema(String str, String str2, String str3, Boolean bool, List list, Map map, List list2, Schema schema, String str4, Integer num, Integer num2, Double d, Double d2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : list2, (i & 128) != 0 ? null : schema, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : num2, (i & 2048) != 0 ? null : d, (i & 4096) != 0 ? null : d2, (i & 8192) != 0 ? null : list3);
    }

    public final String getType() {
        return this.type;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFormat() {
        return this.format;
    }

    public final Boolean getNullable() {
        return this.nullable;
    }

    public final List<String> getEnum() {
        return this.enum;
    }

    public final Map<String, Schema> getProperties() {
        return this.properties;
    }

    public final List<String> getRequired() {
        return this.required;
    }

    public final Schema getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getMinItems() {
        return this.minItems;
    }

    public final Integer getMaxItems() {
        return this.maxItems;
    }

    public final Double getMinimum() {
        return this.minimum;
    }

    public final Double getMaximum() {
        return this.maximum;
    }

    public final List<Schema> getAnyOf() {
        return this.anyOf;
    }

    /* JADX INFO: compiled from: Schema.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007JI\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0010JI\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0010JI\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0010J;\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\b\u001aJN\u0010\u001b\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u001d2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007JO\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0002\u0010%J8\u0010&\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007J\u0016\u0010(\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0007¨\u0006*"}, d2 = {"Lcom/google/firebase/ai/type/Schema$Companion;", "", "<init>", "()V", "boolean", "Lcom/google/firebase/ai/type/Schema;", "description", "", "nullable", "", LinkHeader.Parameters.Title, "integer", "minimum", "", "maximum", "numInt", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/google/firebase/ai/type/Schema;", "long", "numLong", "double", "numDouble", "float", "numFloat", "string", "format", "Lcom/google/firebase/ai/type/StringFormat;", "str", "obj", "properties", "", "optionalProperties", "", "array", "items", "minItems", "", "maxItems", "(Lcom/google/firebase/ai/type/Schema;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/firebase/ai/type/Schema;", "enumeration", "values", "anyOf", "schemas", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Schema array(Schema items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, null, false, null, null, null, 62, null);
        }

        @JvmStatic
        public final Schema array(Schema items, String str) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, false, null, null, null, 60, null);
        }

        @JvmStatic
        public final Schema array(Schema items, String str, boolean z) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, z, null, null, null, 56, null);
        }

        @JvmStatic
        public final Schema array(Schema items, String str, boolean z, String str2) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, z, str2, null, null, 48, null);
        }

        @JvmStatic
        public final Schema array(Schema items, String str, boolean z, String str2, Integer num) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, z, str2, num, null, 32, null);
        }

        @JvmStatic
        /* JADX INFO: renamed from: boolean, reason: not valid java name */
        public final Schema m8993boolean() {
            return boolean$default(this, null, false, null, 7, null);
        }

        @JvmStatic
        /* JADX INFO: renamed from: boolean, reason: not valid java name */
        public final Schema m8994boolean(String str) {
            return boolean$default(this, str, false, null, 6, null);
        }

        @JvmStatic
        /* JADX INFO: renamed from: boolean, reason: not valid java name */
        public final Schema m8995boolean(String str, boolean z) {
            return boolean$default(this, str, z, null, 4, null);
        }

        @JvmStatic
        public final Schema enumeration(List<String> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            return enumeration$default(this, values, null, false, null, 14, null);
        }

        @JvmStatic
        public final Schema enumeration(List<String> values, String str) {
            Intrinsics.checkNotNullParameter(values, "values");
            return enumeration$default(this, values, str, false, null, 12, null);
        }

        @JvmStatic
        public final Schema enumeration(List<String> values, String str, boolean z) {
            Intrinsics.checkNotNullParameter(values, "values");
            return enumeration$default(this, values, str, z, null, 8, null);
        }

        @JvmStatic
        public final Schema numDouble() {
            return numDouble$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final Schema numDouble(String str) {
            return numDouble$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final Schema numDouble(String str, boolean z) {
            return numDouble$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final Schema numDouble(String str, boolean z, String str2) {
            return numDouble$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final Schema numDouble(String str, boolean z, String str2, Double d) {
            return numDouble$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final Schema numFloat() {
            return numFloat$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final Schema numFloat(String str) {
            return numFloat$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final Schema numFloat(String str, boolean z) {
            return numFloat$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final Schema numFloat(String str, boolean z, String str2) {
            return numFloat$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final Schema numFloat(String str, boolean z, String str2, Double d) {
            return numFloat$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final Schema numInt() {
            return numInt$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final Schema numInt(String str) {
            return numInt$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final Schema numInt(String str, boolean z) {
            return numInt$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final Schema numInt(String str, boolean z, String str2) {
            return numInt$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final Schema numInt(String str, boolean z, String str2, Double d) {
            return numInt$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final Schema numLong() {
            return numLong$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final Schema numLong(String str) {
            return numLong$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final Schema numLong(String str, boolean z) {
            return numLong$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final Schema numLong(String str, boolean z, String str2) {
            return numLong$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final Schema numLong(String str, boolean z, String str2, Double d) {
            return numLong$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final Schema obj(Map<String, Schema> properties) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            return obj$default(this, properties, null, null, false, null, 30, null);
        }

        @JvmStatic
        public final Schema obj(Map<String, Schema> properties, List<String> optionalProperties) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, optionalProperties, null, false, null, 28, null);
        }

        @JvmStatic
        public final Schema obj(Map<String, Schema> properties, List<String> optionalProperties, String str) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, optionalProperties, str, false, null, 24, null);
        }

        @JvmStatic
        public final Schema obj(Map<String, Schema> properties, List<String> optionalProperties, String str, boolean z) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, optionalProperties, str, z, null, 16, null);
        }

        @JvmStatic
        public final Schema str() {
            return str$default(this, null, false, null, null, 15, null);
        }

        @JvmStatic
        public final Schema str(String str) {
            return str$default(this, str, false, null, null, 14, null);
        }

        @JvmStatic
        public final Schema str(String str, boolean z) {
            return str$default(this, str, z, null, null, 12, null);
        }

        @JvmStatic
        public final Schema str(String str, boolean z, StringFormat stringFormat) {
            return str$default(this, str, z, stringFormat, null, 8, null);
        }

        private Companion() {
        }

        public static /* synthetic */ Schema boolean$default(Companion companion, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.m8996boolean(str, z, str2);
        }

        @JvmStatic
        /* JADX INFO: renamed from: boolean, reason: not valid java name */
        public final Schema m8996boolean(String description, boolean nullable, String title) {
            return new Schema("BOOLEAN", description, null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, null, null, null, 16116, null);
        }

        public static /* synthetic */ Schema numInt$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                d = null;
            }
            if ((i & 16) != 0) {
                d2 = null;
            }
            return companion.numInt(str, z, str2, d, d2);
        }

        @JvmStatic
        public final Schema numInt(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new Schema("INTEGER", description, "int32", Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 9968, null);
        }

        public static /* synthetic */ Schema numLong$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                d = null;
            }
            if ((i & 16) != 0) {
                d2 = null;
            }
            return companion.numLong(str, z, str2, d, d2);
        }

        @JvmStatic
        public final Schema numLong(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new Schema("INTEGER", description, null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 9972, null);
        }

        public static /* synthetic */ Schema numDouble$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                d = null;
            }
            if ((i & 16) != 0) {
                d2 = null;
            }
            return companion.numDouble(str, z, str2, d, d2);
        }

        @JvmStatic
        public final Schema numDouble(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new Schema("NUMBER", description, null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 9972, null);
        }

        public static /* synthetic */ Schema numFloat$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                d = null;
            }
            if ((i & 16) != 0) {
                d2 = null;
            }
            return companion.numFloat(str, z, str2, d, d2);
        }

        @JvmStatic
        public final Schema numFloat(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new Schema("NUMBER", description, "float", Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 9968, null);
        }

        public static /* synthetic */ Schema str$default(Companion companion, String str, boolean z, StringFormat stringFormat, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                stringFormat = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            return companion.str(str, z, stringFormat, str2);
        }

        @JvmStatic
        public final Schema str(String description, boolean nullable, StringFormat format, String title) {
            return new Schema("STRING", description, format != null ? format.getValue() : null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, null, null, null, 16112, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Schema obj$default(Companion companion, Map map, List list, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                list = CollectionsKt.emptyList();
            }
            List list2 = list;
            String str3 = (i & 4) != 0 ? null : str;
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.obj(map, list2, str3, z, (i & 16) != 0 ? null : str2);
        }

        @JvmStatic
        public final Schema obj(Map<String, Schema> properties, List<String> optionalProperties, String description, boolean nullable, String title) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            if (!properties.keySet().containsAll(optionalProperties)) {
                throw new IllegalArgumentException("All optional properties must be present in properties. Missing: " + CollectionsKt.minus((Iterable) optionalProperties, (Iterable) properties.keySet()));
            }
            return new Schema("OBJECT", description, null, Boolean.valueOf(nullable), null, properties, CollectionsKt.toList(SetsKt.minus((Set) properties.keySet(), (Iterable) CollectionsKt.toSet(optionalProperties))), null, title, null, null, null, null, null, 16020, null);
        }

        public static /* synthetic */ Schema array$default(Companion companion, Schema schema, String str, boolean z, String str2, Integer num, Integer num2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            if ((i & 16) != 0) {
                num = null;
            }
            if ((i & 32) != 0) {
                num2 = null;
            }
            return companion.array(schema, str, z, str2, num, num2);
        }

        @JvmStatic
        public final Schema array(Schema items, String description, boolean nullable, String title, Integer minItems, Integer maxItems) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Schema("ARRAY", description, null, Boolean.valueOf(nullable), null, null, null, items, title, minItems, maxItems, null, null, null, 14452, null);
        }

        public static /* synthetic */ Schema enumeration$default(Companion companion, List list, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            return companion.enumeration(list, str, z, str2);
        }

        @JvmStatic
        public final Schema enumeration(List<String> values, String description, boolean nullable, String title) {
            Intrinsics.checkNotNullParameter(values, "values");
            return new Schema("STRING", description, "enum", Boolean.valueOf(nullable), values, null, null, null, title, null, null, null, null, null, 16096, null);
        }

        @JvmStatic
        public final Schema anyOf(List<Schema> schemas) {
            Intrinsics.checkNotNullParameter(schemas, "schemas");
            return new Schema("ANYOF", null, null, null, null, null, null, null, null, null, null, null, null, schemas, 8190, null);
        }
    }

    public final InternalOpenAPI toInternalOpenApi$com_google_firebase_ai_logic_firebase_ai() {
        LinkedHashMap linkedHashMap;
        ArrayList arrayList = null;
        String str = Intrinsics.areEqual(this.type, "ANYOF") ? null : this.type;
        String str2 = this.description;
        String str3 = this.format;
        Boolean bool = this.nullable;
        List<String> list = this.enum;
        Map<String, Schema> map = this.properties;
        if (map != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap2.put(entry.getKey(), ((Schema) entry.getValue()).toInternalOpenApi$com_google_firebase_ai_logic_firebase_ai());
            }
            linkedHashMap = linkedHashMap2;
        } else {
            linkedHashMap = null;
        }
        List<String> list2 = this.required;
        Schema schema = this.items;
        InternalOpenAPI internalOpenApi$com_google_firebase_ai_logic_firebase_ai = schema != null ? schema.toInternalOpenApi$com_google_firebase_ai_logic_firebase_ai() : null;
        String str4 = this.title;
        Integer num = this.minItems;
        Integer num2 = this.maxItems;
        Double d = this.minimum;
        Double d2 = this.maximum;
        List<Schema> list3 = this.anyOf;
        if (list3 != null) {
            List<Schema> list4 = list3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Schema) it2.next()).toInternalOpenApi$com_google_firebase_ai_logic_firebase_ai());
            }
            arrayList = arrayList2;
        }
        return new InternalOpenAPI(str, str2, str3, bool, list, linkedHashMap, list2, internalOpenApi$com_google_firebase_ai_logic_firebase_ai, str4, num, num2, d, d2, arrayList);
    }

    public final InternalJson toInternalJson$com_google_firebase_ai_logic_firebase_ai() {
        String str;
        Pair pair;
        LinkedHashMap linkedHashMap;
        List listBuild;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList = null;
        if (Intrinsics.areEqual(this.type, "ANYOF") || (Intrinsics.areEqual(this.type, "STRING") && Intrinsics.areEqual(this.format, "enum"))) {
            str = null;
        } else {
            String lowerCase = this.type.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = lowerCase;
        }
        if (Intrinsics.areEqual(str, "integer") && Intrinsics.areEqual(this.format, "int32")) {
            Double d = this.minimum;
            Double dValueOf = Double.valueOf(d != null ? d.doubleValue() : -2.147483648E9d);
            Double d2 = this.maximum;
            pair = TuplesKt.to(dValueOf, Double.valueOf(d2 != null ? d2.doubleValue() : 2.147483647E9d));
        } else {
            pair = TuplesKt.to(this.minimum, this.maximum);
        }
        Double d3 = (Double) pair.component1();
        Double d4 = (Double) pair.component2();
        String str2 = ((Intrinsics.areEqual(str, "integer") && Intrinsics.areEqual(this.format, "int32")) || (Intrinsics.areEqual(str, "number") && Intrinsics.areEqual(this.format, "float")) || Intrinsics.areEqual(this.format, "enum")) ? null : this.format;
        if (Intrinsics.areEqual((Object) this.nullable, (Object) true)) {
            List listListOf = str != null ? CollectionsKt.listOf((Object[]) new String[]{str, AbstractJsonLexerKt.NULL}) : null;
            String str3 = this.description;
            List<String> list = this.enum;
            if (list != null) {
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                listCreateListBuilder.addAll(list);
                listCreateListBuilder.add(AbstractJsonLexerKt.NULL);
                listBuild = CollectionsKt.build(listCreateListBuilder);
            } else {
                listBuild = null;
            }
            Map<String, Schema> map = this.properties;
            if (map != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap3.put(entry.getKey(), ((Schema) entry.getValue()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
                }
                linkedHashMap2 = linkedHashMap3;
            } else {
                linkedHashMap2 = null;
            }
            List<String> list2 = this.required;
            Schema schema = this.items;
            InternalJson internalJson$com_google_firebase_ai_logic_firebase_ai = schema != null ? schema.toInternalJson$com_google_firebase_ai_logic_firebase_ai() : null;
            String str4 = this.title;
            Integer num = this.minItems;
            Integer num2 = this.maxItems;
            List<Schema> list3 = this.anyOf;
            if (list3 != null) {
                List<Schema> list4 = list3;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Schema) it2.next()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
                }
                arrayList = arrayList2;
            }
            return new InternalJsonNullable(listListOf, str3, str2, listBuild, linkedHashMap2, list2, internalJson$com_google_firebase_ai_logic_firebase_ai, str4, num, num2, d3, d4, arrayList);
        }
        String str5 = str2;
        String str6 = this.description;
        List<String> list5 = this.enum;
        Map<String, Schema> map2 = this.properties;
        if (map2 != null) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
            Iterator<T> it3 = map2.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                linkedHashMap4.put(entry2.getKey(), ((Schema) entry2.getValue()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
            }
            linkedHashMap = linkedHashMap4;
        } else {
            linkedHashMap = null;
        }
        List<String> list6 = this.required;
        Schema schema2 = this.items;
        InternalJson internalJson$com_google_firebase_ai_logic_firebase_ai2 = schema2 != null ? schema2.toInternalJson$com_google_firebase_ai_logic_firebase_ai() : null;
        String str7 = this.title;
        Integer num3 = this.minItems;
        Integer num4 = this.maxItems;
        List<Schema> list7 = this.anyOf;
        if (list7 != null) {
            List<Schema> list8 = list7;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
            Iterator<T> it4 = list8.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((Schema) it4.next()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
            }
            arrayList = arrayList3;
        }
        return new InternalJsonNonNull(str, str6, str5, list5, linkedHashMap, list6, internalJson$com_google_firebase_ai_logic_firebase_ai2, str7, num3, num4, d3, d4, arrayList);
    }

    /* JADX INFO: compiled from: Schema.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 Q2\u00020\u0001:\u0002PQBÍ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017BÅ\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001bJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010!J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0017\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000bHÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010>\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010?\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010@\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u00100J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\tHÆ\u0003JÔ\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010CJ\u0014\u0010D\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010F\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010G\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u00002\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0001¢\u0006\u0002\bOR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010-\u001a\u0004\b.\u0010,R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u00101\u001a\u0004\b2\u00100R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$¨\u0006R"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "", "type", "", "description", "format", "nullable", "", "enum", "", "properties", "", "required", "items", LinkHeader.Parameters.Title, "minItems", "", "maxItems", "minimum", "", "maximum", "anyOf", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getDescription", "getFormat", "getNullable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnum", "()Ljava/util/List;", "getProperties", "()Ljava/util/Map;", "getRequired", "getItems", "()Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "getTitle", "getMinItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxItems", "getMinimum", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaximum", "getAnyOf", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class InternalOpenAPI {
        private final List<InternalOpenAPI> anyOf;
        private final String description;
        private final List<String> enum;
        private final String format;
        private final InternalOpenAPI items;
        private final Integer maxItems;
        private final Double maximum;
        private final Integer minItems;
        private final Double minimum;
        private final Boolean nullable;
        private final Map<String, InternalOpenAPI> properties;
        private final List<String> required;
        private final String title;
        private final String type;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalOpenAPI$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalOpenAPI._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalOpenAPI$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalOpenAPI._childSerializers$_anonymous_$0();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalOpenAPI$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalOpenAPI._childSerializers$_anonymous_$1();
            }
        }), null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalOpenAPI$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalOpenAPI._childSerializers$_anonymous_$2();
            }
        })};

        public InternalOpenAPI() {
            this((String) null, (String) null, (String) null, (Boolean) null, (List) null, (Map) null, (List) null, (InternalOpenAPI) null, (String) null, (Integer) null, (Integer) null, (Double) null, (Double) null, (List) null, 16383, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new LinkedHashMapSerializer(StringSerializer.INSTANCE, Schema$InternalOpenAPI$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ArrayListSerializer(Schema$InternalOpenAPI$$serializer.INSTANCE);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getMinItems() {
            return this.minItems;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getMaxItems() {
            return this.maxItems;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Double getMinimum() {
            return this.minimum;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Double getMaximum() {
            return this.maximum;
        }

        public final List<InternalOpenAPI> component14() {
            return this.anyOf;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getNullable() {
            return this.nullable;
        }

        public final List<String> component5() {
            return this.enum;
        }

        public final Map<String, InternalOpenAPI> component6() {
            return this.properties;
        }

        public final List<String> component7() {
            return this.required;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final InternalOpenAPI getItems() {
            return this.items;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final InternalOpenAPI copy(String type, String description, String format, Boolean nullable, List<String> list, Map<String, InternalOpenAPI> properties, List<String> required, InternalOpenAPI items, String title, Integer minItems, Integer maxItems, Double minimum, Double maximum, List<InternalOpenAPI> anyOf) {
            return new InternalOpenAPI(type, description, format, nullable, list, properties, required, items, title, minItems, maxItems, minimum, maximum, anyOf);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InternalOpenAPI)) {
                return false;
            }
            InternalOpenAPI internalOpenAPI = (InternalOpenAPI) other;
            return Intrinsics.areEqual(this.type, internalOpenAPI.type) && Intrinsics.areEqual(this.description, internalOpenAPI.description) && Intrinsics.areEqual(this.format, internalOpenAPI.format) && Intrinsics.areEqual(this.nullable, internalOpenAPI.nullable) && Intrinsics.areEqual(this.enum, internalOpenAPI.enum) && Intrinsics.areEqual(this.properties, internalOpenAPI.properties) && Intrinsics.areEqual(this.required, internalOpenAPI.required) && Intrinsics.areEqual(this.items, internalOpenAPI.items) && Intrinsics.areEqual(this.title, internalOpenAPI.title) && Intrinsics.areEqual(this.minItems, internalOpenAPI.minItems) && Intrinsics.areEqual(this.maxItems, internalOpenAPI.maxItems) && Intrinsics.areEqual((Object) this.minimum, (Object) internalOpenAPI.minimum) && Intrinsics.areEqual((Object) this.maximum, (Object) internalOpenAPI.maximum) && Intrinsics.areEqual(this.anyOf, internalOpenAPI.anyOf);
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.format;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Boolean bool = this.nullable;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            List<String> list = this.enum;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            Map<String, InternalOpenAPI> map = this.properties;
            int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
            List<String> list2 = this.required;
            int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
            InternalOpenAPI internalOpenAPI = this.items;
            int iHashCode8 = (iHashCode7 + (internalOpenAPI == null ? 0 : internalOpenAPI.hashCode())) * 31;
            String str4 = this.title;
            int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.minItems;
            int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.maxItems;
            int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Double d = this.minimum;
            int iHashCode12 = (iHashCode11 + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.maximum;
            int iHashCode13 = (iHashCode12 + (d2 == null ? 0 : d2.hashCode())) * 31;
            List<InternalOpenAPI> list3 = this.anyOf;
            return iHashCode13 + (list3 != null ? list3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("InternalOpenAPI(type=");
            sb.append(this.type).append(", description=").append(this.description).append(", format=").append(this.format).append(", nullable=").append(this.nullable).append(", enum=").append(this.enum).append(", properties=").append(this.properties).append(", required=").append(this.required).append(", items=").append(this.items).append(", title=").append(this.title).append(", minItems=").append(this.minItems).append(", maxItems=").append(this.maxItems).append(", minimum=");
            sb.append(this.minimum).append(", maximum=").append(this.maximum).append(", anyOf=").append(this.anyOf).append(')');
            return sb.toString();
        }

        /* JADX INFO: compiled from: Schema.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalOpenAPI$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InternalOpenAPI> serializer() {
                return Schema$InternalOpenAPI$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InternalOpenAPI(int i, String str, String str2, String str3, Boolean bool, List list, Map map, List list2, InternalOpenAPI internalOpenAPI, String str4, Integer num, Integer num2, Double d, Double d2, List list3, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.type = null;
            } else {
                this.type = str;
            }
            if ((i & 2) == 0) {
                this.description = null;
            } else {
                this.description = str2;
            }
            if ((i & 4) == 0) {
                this.format = null;
            } else {
                this.format = str3;
            }
            if ((i & 8) == 0) {
                this.nullable = false;
            } else {
                this.nullable = bool;
            }
            if ((i & 16) == 0) {
                this.enum = null;
            } else {
                this.enum = list;
            }
            if ((i & 32) == 0) {
                this.properties = null;
            } else {
                this.properties = map;
            }
            if ((i & 64) == 0) {
                this.required = null;
            } else {
                this.required = list2;
            }
            if ((i & 128) == 0) {
                this.items = null;
            } else {
                this.items = internalOpenAPI;
            }
            if ((i & 256) == 0) {
                this.title = null;
            } else {
                this.title = str4;
            }
            if ((i & 512) == 0) {
                this.minItems = null;
            } else {
                this.minItems = num;
            }
            if ((i & 1024) == 0) {
                this.maxItems = null;
            } else {
                this.maxItems = num2;
            }
            if ((i & 2048) == 0) {
                this.minimum = null;
            } else {
                this.minimum = d;
            }
            if ((i & 4096) == 0) {
                this.maximum = null;
            } else {
                this.maximum = d2;
            }
            if ((i & 8192) == 0) {
                this.anyOf = null;
            } else {
                this.anyOf = list3;
            }
        }

        public InternalOpenAPI(String str, String str2, String str3, Boolean bool, List<String> list, Map<String, InternalOpenAPI> map, List<String> list2, InternalOpenAPI internalOpenAPI, String str4, Integer num, Integer num2, Double d, Double d2, List<InternalOpenAPI> list3) {
            this.type = str;
            this.description = str2;
            this.format = str3;
            this.nullable = bool;
            this.enum = list;
            this.properties = map;
            this.required = list2;
            this.items = internalOpenAPI;
            this.title = str4;
            this.minItems = num;
            this.maxItems = num2;
            this.minimum = d;
            this.maximum = d2;
            this.anyOf = list3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(InternalOpenAPI self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.type);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.description != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.description);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.format != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.format);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual((Object) self.nullable, (Object) false)) {
                output.encodeNullableSerializableElement(serialDesc, 3, BooleanSerializer.INSTANCE, self.nullable);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.enum != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.enum);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.properties != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.properties);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.required != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.required);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.items != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, Schema$InternalOpenAPI$$serializer.INSTANCE, self.items);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.title != null) {
                output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.title);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.minItems != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, IntSerializer.INSTANCE, self.minItems);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.maxItems != null) {
                output.encodeNullableSerializableElement(serialDesc, 10, IntSerializer.INSTANCE, self.maxItems);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || self.minimum != null) {
                output.encodeNullableSerializableElement(serialDesc, 11, DoubleSerializer.INSTANCE, self.minimum);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 12) || self.maximum != null) {
                output.encodeNullableSerializableElement(serialDesc, 12, DoubleSerializer.INSTANCE, self.maximum);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 13) && self.anyOf == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.anyOf);
        }

        public final String getType() {
            return this.type;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getFormat() {
            return this.format;
        }

        public /* synthetic */ InternalOpenAPI(String str, String str2, String str3, Boolean bool, List list, Map map, List list2, InternalOpenAPI internalOpenAPI, String str4, Integer num, Integer num2, Double d, Double d2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : bool, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : list2, (i & 128) != 0 ? null : internalOpenAPI, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : num2, (i & 2048) != 0 ? null : d, (i & 4096) != 0 ? null : d2, (i & 8192) != 0 ? null : list3);
        }

        public final Boolean getNullable() {
            return this.nullable;
        }

        public final List<String> getEnum() {
            return this.enum;
        }

        public final Map<String, InternalOpenAPI> getProperties() {
            return this.properties;
        }

        public final List<String> getRequired() {
            return this.required;
        }

        public final InternalOpenAPI getItems() {
            return this.items;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getMinItems() {
            return this.minItems;
        }

        public final Integer getMaxItems() {
            return this.maxItems;
        }

        public final Double getMinimum() {
            return this.minimum;
        }

        public final Double getMaximum() {
            return this.maximum;
        }

        public final List<InternalOpenAPI> getAnyOf() {
            return this.anyOf;
        }
    }

    /* JADX INFO: compiled from: Schema.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bq\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalJson;", "", "Companion", "Lcom/google/firebase/ai/type/Schema$InternalJsonNonNull;", "Lcom/google/firebase/ai/type/Schema$InternalJsonNullable;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public interface InternalJson {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: Schema.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalJson$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/Schema$InternalJson;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final KSerializer<InternalJson> serializer() {
                return new SealedClassSerializer("com.google.firebase.ai.type.Schema.InternalJson", Reflection.getOrCreateKotlinClass(InternalJson.class), new KClass[]{Reflection.getOrCreateKotlinClass(InternalJsonNonNull.class), Reflection.getOrCreateKotlinClass(InternalJsonNullable.class)}, new KSerializer[]{Schema$InternalJsonNonNull$$serializer.INSTANCE, Schema$InternalJsonNullable$$serializer.INSTANCE}, new Annotation[0]);
            }
        }
    }

    /* JADX INFO: compiled from: Schema.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 M2\u00020\u0001:\u0002LMBÁ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015B»\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0017\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00108\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010+J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0003JÈ\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010=J\u0014\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0083\u0004J\n\u0010B\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010C\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001f¨\u0006N"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalJsonNonNull;", "Lcom/google/firebase/ai/type/Schema$InternalJson;", "type", "", "description", "format", "enum", "", "properties", "", "required", "items", LinkHeader.Parameters.Title, "minItems", "", "maxItems", "minimum", "", "maximum", "anyOf", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalJson;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalJson;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getDescription", "getFormat", "getEnum", "()Ljava/util/List;", "getProperties", "()Ljava/util/Map;", "getRequired", "getItems", "()Lcom/google/firebase/ai/type/Schema$InternalJson;", "getTitle", "getMinItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxItems", "getMinimum", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaximum", "getAnyOf", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalJson;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/google/firebase/ai/type/Schema$InternalJsonNonNull;", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class InternalJsonNonNull implements InternalJson {
        private final List<InternalJson> anyOf;
        private final String description;
        private final List<String> enum;
        private final String format;
        private final InternalJson items;
        private final Integer maxItems;
        private final Double maximum;
        private final Integer minItems;
        private final Double minimum;
        private final Map<String, InternalJson> properties;
        private final List<String> required;
        private final String title;
        private final String type;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNonNull$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNonNull._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNonNull$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNonNull._childSerializers$_anonymous_$0();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNonNull$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNonNull._childSerializers$_anonymous_$1();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNonNull$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNonNull._childSerializers$_anonymous_$2();
            }
        }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNonNull$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNonNull._childSerializers$_anonymous_$3();
            }
        })};

        public InternalJsonNonNull() {
            this((String) null, (String) null, (String) null, (List) null, (Map) null, (List) null, (InternalJson) null, (String) null, (Integer) null, (Integer) null, (Double) null, (Double) null, (List) null, 8191, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new LinkedHashMapSerializer(StringSerializer.INSTANCE, InternalJson.INSTANCE.serializer());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return InternalJson.INSTANCE.serializer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
            return new ArrayListSerializer(InternalJson.INSTANCE.serializer());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InternalJsonNonNull copy$default(InternalJsonNonNull internalJsonNonNull, String str, String str2, String str3, List list, Map map, List list2, InternalJson internalJson, String str4, Integer num, Integer num2, Double d, Double d2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internalJsonNonNull.type;
            }
            return internalJsonNonNull.copy(str, (i & 2) != 0 ? internalJsonNonNull.description : str2, (i & 4) != 0 ? internalJsonNonNull.format : str3, (i & 8) != 0 ? internalJsonNonNull.enum : list, (i & 16) != 0 ? internalJsonNonNull.properties : map, (i & 32) != 0 ? internalJsonNonNull.required : list2, (i & 64) != 0 ? internalJsonNonNull.items : internalJson, (i & 128) != 0 ? internalJsonNonNull.title : str4, (i & 256) != 0 ? internalJsonNonNull.minItems : num, (i & 512) != 0 ? internalJsonNonNull.maxItems : num2, (i & 1024) != 0 ? internalJsonNonNull.minimum : d, (i & 2048) != 0 ? internalJsonNonNull.maximum : d2, (i & 4096) != 0 ? internalJsonNonNull.anyOf : list3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getMaxItems() {
            return this.maxItems;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Double getMinimum() {
            return this.minimum;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Double getMaximum() {
            return this.maximum;
        }

        public final List<InternalJson> component13() {
            return this.anyOf;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        public final List<String> component4() {
            return this.enum;
        }

        public final Map<String, InternalJson> component5() {
            return this.properties;
        }

        public final List<String> component6() {
            return this.required;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final InternalJson getItems() {
            return this.items;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getMinItems() {
            return this.minItems;
        }

        public final InternalJsonNonNull copy(String type, String description, String format, List<String> list, Map<String, ? extends InternalJson> properties, List<String> required, InternalJson items, String title, Integer minItems, Integer maxItems, Double minimum, Double maximum, List<? extends InternalJson> anyOf) {
            return new InternalJsonNonNull(type, description, format, list, properties, required, items, title, minItems, maxItems, minimum, maximum, anyOf);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InternalJsonNonNull)) {
                return false;
            }
            InternalJsonNonNull internalJsonNonNull = (InternalJsonNonNull) other;
            return Intrinsics.areEqual(this.type, internalJsonNonNull.type) && Intrinsics.areEqual(this.description, internalJsonNonNull.description) && Intrinsics.areEqual(this.format, internalJsonNonNull.format) && Intrinsics.areEqual(this.enum, internalJsonNonNull.enum) && Intrinsics.areEqual(this.properties, internalJsonNonNull.properties) && Intrinsics.areEqual(this.required, internalJsonNonNull.required) && Intrinsics.areEqual(this.items, internalJsonNonNull.items) && Intrinsics.areEqual(this.title, internalJsonNonNull.title) && Intrinsics.areEqual(this.minItems, internalJsonNonNull.minItems) && Intrinsics.areEqual(this.maxItems, internalJsonNonNull.maxItems) && Intrinsics.areEqual((Object) this.minimum, (Object) internalJsonNonNull.minimum) && Intrinsics.areEqual((Object) this.maximum, (Object) internalJsonNonNull.maximum) && Intrinsics.areEqual(this.anyOf, internalJsonNonNull.anyOf);
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.format;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<String> list = this.enum;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            Map<String, InternalJson> map = this.properties;
            int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
            List<String> list2 = this.required;
            int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
            InternalJson internalJson = this.items;
            int iHashCode7 = (iHashCode6 + (internalJson == null ? 0 : internalJson.hashCode())) * 31;
            String str4 = this.title;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.minItems;
            int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.maxItems;
            int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Double d = this.minimum;
            int iHashCode11 = (iHashCode10 + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.maximum;
            int iHashCode12 = (iHashCode11 + (d2 == null ? 0 : d2.hashCode())) * 31;
            List<InternalJson> list3 = this.anyOf;
            return iHashCode12 + (list3 != null ? list3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("InternalJsonNonNull(type=");
            sb.append(this.type).append(", description=").append(this.description).append(", format=").append(this.format).append(", enum=").append(this.enum).append(", properties=").append(this.properties).append(", required=").append(this.required).append(", items=").append(this.items).append(", title=").append(this.title).append(", minItems=").append(this.minItems).append(", maxItems=").append(this.maxItems).append(", minimum=").append(this.minimum).append(", maximum=");
            sb.append(this.maximum).append(", anyOf=").append(this.anyOf).append(')');
            return sb.toString();
        }

        /* JADX INFO: compiled from: Schema.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalJsonNonNull$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/Schema$InternalJsonNonNull;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InternalJsonNonNull> serializer() {
                return Schema$InternalJsonNonNull$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InternalJsonNonNull(int i, String str, String str2, String str3, List list, Map map, List list2, InternalJson internalJson, String str4, Integer num, Integer num2, Double d, Double d2, List list3, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.type = null;
            } else {
                this.type = str;
            }
            if ((i & 2) == 0) {
                this.description = null;
            } else {
                this.description = str2;
            }
            if ((i & 4) == 0) {
                this.format = null;
            } else {
                this.format = str3;
            }
            if ((i & 8) == 0) {
                this.enum = null;
            } else {
                this.enum = list;
            }
            if ((i & 16) == 0) {
                this.properties = null;
            } else {
                this.properties = map;
            }
            if ((i & 32) == 0) {
                this.required = null;
            } else {
                this.required = list2;
            }
            if ((i & 64) == 0) {
                this.items = null;
            } else {
                this.items = internalJson;
            }
            if ((i & 128) == 0) {
                this.title = null;
            } else {
                this.title = str4;
            }
            if ((i & 256) == 0) {
                this.minItems = null;
            } else {
                this.minItems = num;
            }
            if ((i & 512) == 0) {
                this.maxItems = null;
            } else {
                this.maxItems = num2;
            }
            if ((i & 1024) == 0) {
                this.minimum = null;
            } else {
                this.minimum = d;
            }
            if ((i & 2048) == 0) {
                this.maximum = null;
            } else {
                this.maximum = d2;
            }
            if ((i & 4096) == 0) {
                this.anyOf = null;
            } else {
                this.anyOf = list3;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InternalJsonNonNull(String str, String str2, String str3, List<String> list, Map<String, ? extends InternalJson> map, List<String> list2, InternalJson internalJson, String str4, Integer num, Integer num2, Double d, Double d2, List<? extends InternalJson> list3) {
            this.type = str;
            this.description = str2;
            this.format = str3;
            this.enum = list;
            this.properties = map;
            this.required = list2;
            this.items = internalJson;
            this.title = str4;
            this.minItems = num;
            this.maxItems = num2;
            this.minimum = d;
            this.maximum = d2;
            this.anyOf = list3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(InternalJsonNonNull self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.type);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.description != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.description);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.format != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.format);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.enum != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.enum);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.properties != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.properties);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.required != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.required);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.items != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.items);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.title != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.title);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.minItems != null) {
                output.encodeNullableSerializableElement(serialDesc, 8, IntSerializer.INSTANCE, self.minItems);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.maxItems != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, IntSerializer.INSTANCE, self.maxItems);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.minimum != null) {
                output.encodeNullableSerializableElement(serialDesc, 10, DoubleSerializer.INSTANCE, self.minimum);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || self.maximum != null) {
                output.encodeNullableSerializableElement(serialDesc, 11, DoubleSerializer.INSTANCE, self.maximum);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.anyOf == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.anyOf);
        }

        public /* synthetic */ InternalJsonNonNull(String str, String str2, String str3, List list, Map map, List list2, InternalJson internalJson, String str4, Integer num, Integer num2, Double d, Double d2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : map, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : internalJson, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : d, (i & 2048) != 0 ? null : d2, (i & 4096) != 0 ? null : list3);
        }

        public final String getType() {
            return this.type;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getFormat() {
            return this.format;
        }

        public final List<String> getEnum() {
            return this.enum;
        }

        public final Map<String, InternalJson> getProperties() {
            return this.properties;
        }

        public final List<String> getRequired() {
            return this.required;
        }

        public final InternalJson getItems() {
            return this.items;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getMinItems() {
            return this.minItems;
        }

        public final Integer getMaxItems() {
            return this.maxItems;
        }

        public final Double getMinimum() {
            return this.minimum;
        }

        public final Double getMaximum() {
            return this.maximum;
        }

        public final List<InternalJson> getAnyOf() {
            return this.anyOf;
        }
    }

    /* JADX INFO: compiled from: Schema.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 M2\u00020\u0001:\u0002LMBÇ\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015BÁ\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00108\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010+J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003JÎ\u0001\u0010<\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010=J\u0014\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0083\u0004J\n\u0010B\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010C\u001a\u00020\u0004HÖ\u0081\u0004J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001b¨\u0006N"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalJsonNullable;", "Lcom/google/firebase/ai/type/Schema$InternalJson;", "type", "", "", "description", "format", "enum", "properties", "", "required", "items", LinkHeader.Parameters.Title, "minItems", "", "maxItems", "minimum", "", "maximum", "anyOf", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalJson;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalJson;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/util/List;", "getDescription", "()Ljava/lang/String;", "getFormat", "getEnum", "getProperties", "()Ljava/util/Map;", "getRequired", "getItems", "()Lcom/google/firebase/ai/type/Schema$InternalJson;", "getTitle", "getMinItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxItems", "getMinimum", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaximum", "getAnyOf", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/Schema$InternalJson;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/google/firebase/ai/type/Schema$InternalJsonNullable;", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class InternalJsonNullable implements InternalJson {
        private final List<InternalJson> anyOf;
        private final String description;
        private final List<String> enum;
        private final String format;
        private final InternalJson items;
        private final Integer maxItems;
        private final Double maximum;
        private final Integer minItems;
        private final Double minimum;
        private final Map<String, InternalJson> properties;
        private final List<String> required;
        private final String title;
        private final List<String> type;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNullable$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNullable._childSerializers$_anonymous_();
            }
        }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNullable$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNullable._childSerializers$_anonymous_$0();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNullable$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNullable._childSerializers$_anonymous_$1();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNullable$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNullable._childSerializers$_anonymous_$2();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNullable$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNullable._childSerializers$_anonymous_$3();
            }
        }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Schema$InternalJsonNullable$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Schema.InternalJsonNullable._childSerializers$_anonymous_$4();
            }
        })};

        public InternalJsonNullable() {
            this((List) null, (String) null, (String) null, (List) null, (Map) null, (List) null, (InternalJson) null, (String) null, (Integer) null, (Integer) null, (Double) null, (Double) null, (List) null, 8191, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new LinkedHashMapSerializer(StringSerializer.INSTANCE, InternalJson.INSTANCE.serializer());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
            return InternalJson.INSTANCE.serializer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
            return new ArrayListSerializer(InternalJson.INSTANCE.serializer());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InternalJsonNullable copy$default(InternalJsonNullable internalJsonNullable, List list, String str, String str2, List list2, Map map, List list3, InternalJson internalJson, String str3, Integer num, Integer num2, Double d, Double d2, List list4, int i, Object obj) {
            if ((i & 1) != 0) {
                list = internalJsonNullable.type;
            }
            return internalJsonNullable.copy(list, (i & 2) != 0 ? internalJsonNullable.description : str, (i & 4) != 0 ? internalJsonNullable.format : str2, (i & 8) != 0 ? internalJsonNullable.enum : list2, (i & 16) != 0 ? internalJsonNullable.properties : map, (i & 32) != 0 ? internalJsonNullable.required : list3, (i & 64) != 0 ? internalJsonNullable.items : internalJson, (i & 128) != 0 ? internalJsonNullable.title : str3, (i & 256) != 0 ? internalJsonNullable.minItems : num, (i & 512) != 0 ? internalJsonNullable.maxItems : num2, (i & 1024) != 0 ? internalJsonNullable.minimum : d, (i & 2048) != 0 ? internalJsonNullable.maximum : d2, (i & 4096) != 0 ? internalJsonNullable.anyOf : list4);
        }

        public final List<String> component1() {
            return this.type;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getMaxItems() {
            return this.maxItems;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Double getMinimum() {
            return this.minimum;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Double getMaximum() {
            return this.maximum;
        }

        public final List<InternalJson> component13() {
            return this.anyOf;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        public final List<String> component4() {
            return this.enum;
        }

        public final Map<String, InternalJson> component5() {
            return this.properties;
        }

        public final List<String> component6() {
            return this.required;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final InternalJson getItems() {
            return this.items;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getMinItems() {
            return this.minItems;
        }

        public final InternalJsonNullable copy(List<String> type, String description, String format, List<String> list, Map<String, ? extends InternalJson> properties, List<String> required, InternalJson items, String title, Integer minItems, Integer maxItems, Double minimum, Double maximum, List<? extends InternalJson> anyOf) {
            return new InternalJsonNullable(type, description, format, list, properties, required, items, title, minItems, maxItems, minimum, maximum, anyOf);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InternalJsonNullable)) {
                return false;
            }
            InternalJsonNullable internalJsonNullable = (InternalJsonNullable) other;
            return Intrinsics.areEqual(this.type, internalJsonNullable.type) && Intrinsics.areEqual(this.description, internalJsonNullable.description) && Intrinsics.areEqual(this.format, internalJsonNullable.format) && Intrinsics.areEqual(this.enum, internalJsonNullable.enum) && Intrinsics.areEqual(this.properties, internalJsonNullable.properties) && Intrinsics.areEqual(this.required, internalJsonNullable.required) && Intrinsics.areEqual(this.items, internalJsonNullable.items) && Intrinsics.areEqual(this.title, internalJsonNullable.title) && Intrinsics.areEqual(this.minItems, internalJsonNullable.minItems) && Intrinsics.areEqual(this.maxItems, internalJsonNullable.maxItems) && Intrinsics.areEqual((Object) this.minimum, (Object) internalJsonNullable.minimum) && Intrinsics.areEqual((Object) this.maximum, (Object) internalJsonNullable.maximum) && Intrinsics.areEqual(this.anyOf, internalJsonNullable.anyOf);
        }

        public int hashCode() {
            List<String> list = this.type;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.description;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.format;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list2 = this.enum;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Map<String, InternalJson> map = this.properties;
            int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
            List<String> list3 = this.required;
            int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
            InternalJson internalJson = this.items;
            int iHashCode7 = (iHashCode6 + (internalJson == null ? 0 : internalJson.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.minItems;
            int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.maxItems;
            int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Double d = this.minimum;
            int iHashCode11 = (iHashCode10 + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.maximum;
            int iHashCode12 = (iHashCode11 + (d2 == null ? 0 : d2.hashCode())) * 31;
            List<InternalJson> list4 = this.anyOf;
            return iHashCode12 + (list4 != null ? list4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("InternalJsonNullable(type=");
            sb.append(this.type).append(", description=").append(this.description).append(", format=").append(this.format).append(", enum=").append(this.enum).append(", properties=").append(this.properties).append(", required=").append(this.required).append(", items=").append(this.items).append(", title=").append(this.title).append(", minItems=").append(this.minItems).append(", maxItems=").append(this.maxItems).append(", minimum=").append(this.minimum).append(", maximum=");
            sb.append(this.maximum).append(", anyOf=").append(this.anyOf).append(')');
            return sb.toString();
        }

        /* JADX INFO: compiled from: Schema.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/Schema$InternalJsonNullable$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/Schema$InternalJsonNullable;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InternalJsonNullable> serializer() {
                return Schema$InternalJsonNullable$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InternalJsonNullable(int i, List list, String str, String str2, List list2, Map map, List list3, InternalJson internalJson, String str3, Integer num, Integer num2, Double d, Double d2, List list4, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.type = null;
            } else {
                this.type = list;
            }
            if ((i & 2) == 0) {
                this.description = null;
            } else {
                this.description = str;
            }
            if ((i & 4) == 0) {
                this.format = null;
            } else {
                this.format = str2;
            }
            if ((i & 8) == 0) {
                this.enum = null;
            } else {
                this.enum = list2;
            }
            if ((i & 16) == 0) {
                this.properties = null;
            } else {
                this.properties = map;
            }
            if ((i & 32) == 0) {
                this.required = null;
            } else {
                this.required = list3;
            }
            if ((i & 64) == 0) {
                this.items = null;
            } else {
                this.items = internalJson;
            }
            if ((i & 128) == 0) {
                this.title = null;
            } else {
                this.title = str3;
            }
            if ((i & 256) == 0) {
                this.minItems = null;
            } else {
                this.minItems = num;
            }
            if ((i & 512) == 0) {
                this.maxItems = null;
            } else {
                this.maxItems = num2;
            }
            if ((i & 1024) == 0) {
                this.minimum = null;
            } else {
                this.minimum = d;
            }
            if ((i & 2048) == 0) {
                this.maximum = null;
            } else {
                this.maximum = d2;
            }
            if ((i & 4096) == 0) {
                this.anyOf = null;
            } else {
                this.anyOf = list4;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InternalJsonNullable(List<String> list, String str, String str2, List<String> list2, Map<String, ? extends InternalJson> map, List<String> list3, InternalJson internalJson, String str3, Integer num, Integer num2, Double d, Double d2, List<? extends InternalJson> list4) {
            this.type = list;
            this.description = str;
            this.format = str2;
            this.enum = list2;
            this.properties = map;
            this.required = list3;
            this.items = internalJson;
            this.title = str3;
            this.minItems = num;
            this.maxItems = num2;
            this.minimum = d;
            this.maximum = d2;
            this.anyOf = list4;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(InternalJsonNullable self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.description != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.description);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.format != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.format);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.enum != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.enum);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.properties != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.properties);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.required != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.required);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.items != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.items);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.title != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.title);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.minItems != null) {
                output.encodeNullableSerializableElement(serialDesc, 8, IntSerializer.INSTANCE, self.minItems);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.maxItems != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, IntSerializer.INSTANCE, self.maxItems);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.minimum != null) {
                output.encodeNullableSerializableElement(serialDesc, 10, DoubleSerializer.INSTANCE, self.minimum);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || self.maximum != null) {
                output.encodeNullableSerializableElement(serialDesc, 11, DoubleSerializer.INSTANCE, self.maximum);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.anyOf == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.anyOf);
        }

        public /* synthetic */ InternalJsonNullable(List list, String str, String str2, List list2, Map map, List list3, InternalJson internalJson, String str3, Integer num, Integer num2, Double d, Double d2, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : map, (i & 32) != 0 ? null : list3, (i & 64) != 0 ? null : internalJson, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : d, (i & 2048) != 0 ? null : d2, (i & 4096) != 0 ? null : list4);
        }

        public final List<String> getType() {
            return this.type;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getFormat() {
            return this.format;
        }

        public final List<String> getEnum() {
            return this.enum;
        }

        public final Map<String, InternalJson> getProperties() {
            return this.properties;
        }

        public final List<String> getRequired() {
            return this.required;
        }

        public final InternalJson getItems() {
            return this.items;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getMinItems() {
            return this.minItems;
        }

        public final Integer getMaxItems() {
            return this.maxItems;
        }

        public final Double getMinimum() {
            return this.minimum;
        }

        public final Double getMaximum() {
            return this.maximum;
        }

        public final List<InternalJson> getAnyOf() {
            return this.anyOf;
        }
    }
}
