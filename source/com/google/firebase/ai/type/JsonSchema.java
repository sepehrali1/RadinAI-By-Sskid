package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: JsonSchema.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 :*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0001:Bå\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0018\u00010\f¢\u0006\u0004\b\u0019\u0010\u001aJ\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000006J\r\u00107\u001a\u000208H\u0000¢\u0006\u0002\b9R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R#\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0017\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010.\u001a\u0004\b/\u0010-R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00102\u001a\u0004\b3\u00101R\u001d\u0010\u0018\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%¨\u0006;"}, d2 = {"Lcom/google/firebase/ai/type/JsonSchema;", ExifInterface.GPS_DIRECTION_TRUE, "", "type", "", "clazz", "Lkotlin/reflect/KClass;", "description", "format", "nullable", "", "enum", "", "properties", "", "required", "items", LinkHeader.Parameters.Title, "minItems", "", "maxItems", "minimum", "", "maximum", "anyOf", "<init>", "(Ljava/lang/String;Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/google/firebase/ai/type/JsonSchema;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getClazz", "()Lkotlin/reflect/KClass;", "getDescription", "getFormat", "getNullable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnum", "()Ljava/util/List;", "getProperties", "()Ljava/util/Map;", "getRequired", "getItems", "()Lcom/google/firebase/ai/type/JsonSchema;", "getTitle", "getMinItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxItems", "getMinimum", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaximum", "getAnyOf", "getSerializer", "Lkotlinx/serialization/KSerializer;", "toInternalJson", "Lcom/google/firebase/ai/type/Schema$InternalJson;", "toInternalJson$com_google_firebase_ai_logic_firebase_ai", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class JsonSchema<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<JsonSchema<?>> anyOf;
    private final KClass<T> clazz;
    private final String description;
    private final List<String> enum;
    private final String format;
    private final JsonSchema<?> items;
    private final Integer maxItems;
    private final Double maximum;
    private final Integer minItems;
    private final Double minimum;
    private final Boolean nullable;
    private final Map<String, JsonSchema<?>> properties;
    private final List<String> required;
    private final String title;
    private final String type;

    @JvmStatic
    public static final JsonSchema<String> anyOf(List<? extends JsonSchema<?>> list) {
        return INSTANCE.anyOf(list);
    }

    @JvmStatic
    public static final <T> JsonSchema<List<T>> array(JsonSchema<T> jsonSchema) {
        return INSTANCE.array(jsonSchema);
    }

    @JvmStatic
    public static final <T> JsonSchema<List<T>> array(JsonSchema<T> jsonSchema, String str) {
        return INSTANCE.array(jsonSchema, str);
    }

    @JvmStatic
    public static final <T> JsonSchema<List<T>> array(JsonSchema<T> jsonSchema, String str, boolean z) {
        return INSTANCE.array(jsonSchema, str, z);
    }

    @JvmStatic
    public static final <T> JsonSchema<List<T>> array(JsonSchema<T> jsonSchema, String str, boolean z, String str2) {
        return INSTANCE.array(jsonSchema, str, z, str2);
    }

    @JvmStatic
    public static final <T> JsonSchema<List<T>> array(JsonSchema<T> jsonSchema, String str, boolean z, String str2, Integer num) {
        return INSTANCE.array(jsonSchema, str, z, str2, num);
    }

    @JvmStatic
    public static final <T> JsonSchema<List<T>> array(JsonSchema<T> jsonSchema, String str, boolean z, String str2, Integer num, Integer num2) {
        return INSTANCE.array(jsonSchema, str, z, str2, num, num2);
    }

    @JvmStatic
    public static final JsonSchema<Boolean> bool() {
        return INSTANCE.bool();
    }

    @JvmStatic
    public static final JsonSchema<Boolean> bool(String str) {
        return INSTANCE.bool(str);
    }

    @JvmStatic
    public static final JsonSchema<Boolean> bool(String str, boolean z) {
        return INSTANCE.bool(str, z);
    }

    @JvmStatic
    public static final JsonSchema<Boolean> bool(String str, boolean z, String str2) {
        return INSTANCE.bool(str, z, str2);
    }

    @JvmStatic
    public static final JsonSchema<String> enumeration(List<String> list) {
        return INSTANCE.enumeration(list);
    }

    @JvmStatic
    public static final JsonSchema<String> enumeration(List<String> list, String str) {
        return INSTANCE.enumeration(list, str);
    }

    @JvmStatic
    public static final JsonSchema<String> enumeration(List<String> list, String str, boolean z) {
        return INSTANCE.enumeration(list, str, z);
    }

    @JvmStatic
    public static final JsonSchema<String> enumeration(List<String> list, String str, boolean z, String str2) {
        return INSTANCE.enumeration(list, str, z, str2);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> enumeration(List<String> list, KClass<T> kClass) {
        return INSTANCE.enumeration(list, kClass);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> enumeration(List<String> list, KClass<T> kClass, String str) {
        return INSTANCE.enumeration(list, kClass, str);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> enumeration(List<String> list, KClass<T> kClass, String str, boolean z) {
        return INSTANCE.enumeration(list, kClass, str, z);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> enumeration(List<String> list, KClass<T> kClass, String str, boolean z, String str2) {
        return INSTANCE.enumeration(list, kClass, str, z, str2);
    }

    @JvmStatic
    public static final JsonSchema<Double> numDouble() {
        return INSTANCE.numDouble();
    }

    @JvmStatic
    public static final JsonSchema<Double> numDouble(String str) {
        return INSTANCE.numDouble(str);
    }

    @JvmStatic
    public static final JsonSchema<Double> numDouble(String str, boolean z) {
        return INSTANCE.numDouble(str, z);
    }

    @JvmStatic
    public static final JsonSchema<Double> numDouble(String str, boolean z, String str2) {
        return INSTANCE.numDouble(str, z, str2);
    }

    @JvmStatic
    public static final JsonSchema<Double> numDouble(String str, boolean z, String str2, Double d) {
        return INSTANCE.numDouble(str, z, str2, d);
    }

    @JvmStatic
    public static final JsonSchema<Double> numDouble(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numDouble(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final JsonSchema<Float> numFloat() {
        return INSTANCE.numFloat();
    }

    @JvmStatic
    public static final JsonSchema<Float> numFloat(String str) {
        return INSTANCE.numFloat(str);
    }

    @JvmStatic
    public static final JsonSchema<Float> numFloat(String str, boolean z) {
        return INSTANCE.numFloat(str, z);
    }

    @JvmStatic
    public static final JsonSchema<Float> numFloat(String str, boolean z, String str2) {
        return INSTANCE.numFloat(str, z, str2);
    }

    @JvmStatic
    public static final JsonSchema<Float> numFloat(String str, boolean z, String str2, Double d) {
        return INSTANCE.numFloat(str, z, str2, d);
    }

    @JvmStatic
    public static final JsonSchema<Float> numFloat(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numFloat(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final JsonSchema<Integer> numInt() {
        return INSTANCE.numInt();
    }

    @JvmStatic
    public static final JsonSchema<Integer> numInt(String str) {
        return INSTANCE.numInt(str);
    }

    @JvmStatic
    public static final JsonSchema<Integer> numInt(String str, boolean z) {
        return INSTANCE.numInt(str, z);
    }

    @JvmStatic
    public static final JsonSchema<Integer> numInt(String str, boolean z, String str2) {
        return INSTANCE.numInt(str, z, str2);
    }

    @JvmStatic
    public static final JsonSchema<Integer> numInt(String str, boolean z, String str2, Double d) {
        return INSTANCE.numInt(str, z, str2, d);
    }

    @JvmStatic
    public static final JsonSchema<Integer> numInt(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numInt(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final JsonSchema<Long> numLong() {
        return INSTANCE.numLong();
    }

    @JvmStatic
    public static final JsonSchema<Long> numLong(String str) {
        return INSTANCE.numLong(str);
    }

    @JvmStatic
    public static final JsonSchema<Long> numLong(String str, boolean z) {
        return INSTANCE.numLong(str, z);
    }

    @JvmStatic
    public static final JsonSchema<Long> numLong(String str, boolean z, String str2) {
        return INSTANCE.numLong(str, z, str2);
    }

    @JvmStatic
    public static final JsonSchema<Long> numLong(String str, boolean z, String str2, Double d) {
        return INSTANCE.numLong(str, z, str2, d);
    }

    @JvmStatic
    public static final JsonSchema<Long> numLong(String str, boolean z, String str2, Double d, Double d2) {
        return INSTANCE.numLong(str, z, str2, d, d2);
    }

    @JvmStatic
    public static final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> map) {
        return INSTANCE.obj(map);
    }

    @JvmStatic
    public static final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> map, List<String> list) {
        return INSTANCE.obj(map, list);
    }

    @JvmStatic
    public static final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> map, List<String> list, String str) {
        return INSTANCE.obj(map, list, str);
    }

    @JvmStatic
    public static final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> map, List<String> list, String str, boolean z) {
        return INSTANCE.obj(map, list, str, z);
    }

    @JvmStatic
    public static final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> map, List<String> list, String str, boolean z, String str2) {
        return INSTANCE.obj(map, list, str, z, str2);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> map, KClass<T> kClass) {
        return INSTANCE.obj(map, kClass);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> map, KClass<T> kClass, List<String> list) {
        return INSTANCE.obj(map, kClass, list);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> map, KClass<T> kClass, List<String> list, String str) {
        return INSTANCE.obj(map, kClass, list, str);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> map, KClass<T> kClass, List<String> list, String str, boolean z) {
        return INSTANCE.obj(map, kClass, list, str, z);
    }

    @JvmStatic
    public static final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> map, KClass<T> kClass, List<String> list, String str, boolean z, String str2) {
        return INSTANCE.obj(map, kClass, list, str, z, str2);
    }

    @JvmStatic
    public static final JsonSchema<String> string() {
        return INSTANCE.string();
    }

    @JvmStatic
    public static final JsonSchema<String> string(String str) {
        return INSTANCE.string(str);
    }

    @JvmStatic
    public static final JsonSchema<String> string(String str, boolean z) {
        return INSTANCE.string(str, z);
    }

    @JvmStatic
    public static final JsonSchema<String> string(String str, boolean z, StringFormat stringFormat) {
        return INSTANCE.string(str, z, stringFormat);
    }

    @JvmStatic
    public static final JsonSchema<String> string(String str, boolean z, StringFormat stringFormat, String str2) {
        return INSTANCE.string(str, z, stringFormat, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSchema(String type, KClass<T> clazz, String str, String str2, Boolean bool, List<String> list, Map<String, ? extends JsonSchema<?>> map, List<String> list2, JsonSchema<?> jsonSchema, String str3, Integer num, Integer num2, Double d, Double d2, List<? extends JsonSchema<?>> list3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.type = type;
        this.clazz = clazz;
        this.description = str;
        this.format = str2;
        this.nullable = bool;
        this.enum = list;
        this.properties = map;
        this.required = list2;
        this.items = jsonSchema;
        this.title = str3;
        this.minItems = num;
        this.maxItems = num2;
        this.minimum = d;
        this.maximum = d2;
        this.anyOf = list3;
    }

    public /* synthetic */ JsonSchema(String str, KClass kClass, String str2, String str3, Boolean bool, List list, Map map, List list2, JsonSchema jsonSchema, String str4, Integer num, Integer num2, Double d, Double d2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kClass, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : map, (i & 128) != 0 ? null : list2, (i & 256) != 0 ? null : jsonSchema, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : num, (i & 2048) != 0 ? null : num2, (i & 4096) != 0 ? null : d, (i & 8192) != 0 ? null : d2, (i & 16384) != 0 ? null : list3);
    }

    public final String getType() {
        return this.type;
    }

    public final KClass<T> getClazz() {
        return this.clazz;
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

    public final Map<String, JsonSchema<?>> getProperties() {
        return this.properties;
    }

    public final List<String> getRequired() {
        return this.required;
    }

    public final JsonSchema<?> getItems() {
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

    public final List<JsonSchema<?>> getAnyOf() {
        return this.anyOf;
    }

    public final KSerializer<T> getSerializer() {
        KSerializer<T> kSerializerListSerializer;
        KSerializer kSerializerSerializerOrNull;
        if (StringsKt.equals$default(this.clazz.getSimpleName(), "List", false, 2, null)) {
            JsonSchema<?> jsonSchema = this.items;
            KClass<?> kClass = jsonSchema != null ? jsonSchema.clazz : null;
            if (kClass == null || (kSerializerSerializerOrNull = SerializersKt.serializerOrNull(kClass)) == null) {
                throw new RuntimeException("Object type " + (kClass != null ? kClass.getQualifiedName() : null) + " is not @Serializable");
            }
            kSerializerListSerializer = BuiltinSerializersKt.ListSerializer(kSerializerSerializerOrNull);
        } else {
            KSerializer<T> kSerializerSerializerOrNull2 = SerializersKt.serializerOrNull(this.clazz);
            if (kSerializerSerializerOrNull2 == null) {
                throw new RuntimeException("Object type " + this.clazz.getQualifiedName() + " is not @Serializable");
            }
            kSerializerListSerializer = kSerializerSerializerOrNull2;
        }
        Intrinsics.checkNotNull(kSerializerListSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.google.firebase.ai.type.JsonSchema>");
        return kSerializerListSerializer;
    }

    /* JADX INFO: compiled from: JsonSchema.kt */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\b\u000bJO\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012JO\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0012JO\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0012JO\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u0012J<\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0007JX\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00052\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050!2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0#2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0007Jp\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H$0\u0005\"\b\b\u0001\u0010$*\u00020\u00012\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050!2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H$0&2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0#2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0007Jk\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H$0#0\u0005\"\b\b\u0001\u0010$*\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H$0\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0002\u0010,J>\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0#2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0007JV\u0010-\u001a\b\u0012\u0004\u0012\u0002H$0\u0005\"\b\b\u0001\u0010$*\u00020\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0#2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H$0&2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0007J \u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0010\u00100\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050#H\u0007¨\u00061"}, d2 = {"Lcom/google/firebase/ai/type/JsonSchema$Companion;", "", "<init>", "()V", "boolean", "Lcom/google/firebase/ai/type/JsonSchema;", "", "description", "", "nullable", LinkHeader.Parameters.Title, "bool", "integer", "Ljava/lang/Integer;", "minimum", "", "maximum", "numInt", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/google/firebase/ai/type/JsonSchema;", "long", "", "numLong", "double", "numDouble", "float", "", "numFloat", "string", "format", "Lcom/google/firebase/ai/type/StringFormat;", "obj", "Lkotlinx/serialization/json/JsonObject;", "properties", "", "optionalProperties", "", ExifInterface.GPS_DIRECTION_TRUE, "clazz", "Lkotlin/reflect/KClass;", "array", "items", "minItems", "", "maxItems", "(Lcom/google/firebase/ai/type/JsonSchema;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/firebase/ai/type/JsonSchema;", "enumeration", "values", "anyOf", "schemas", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final <T> JsonSchema<List<T>> array(JsonSchema<T> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, null, false, null, null, null, 62, null);
        }

        @JvmStatic
        public final <T> JsonSchema<List<T>> array(JsonSchema<T> items, String str) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, false, null, null, null, 60, null);
        }

        @JvmStatic
        public final <T> JsonSchema<List<T>> array(JsonSchema<T> items, String str, boolean z) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, z, null, null, null, 56, null);
        }

        @JvmStatic
        public final <T> JsonSchema<List<T>> array(JsonSchema<T> items, String str, boolean z, String str2) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, z, str2, null, null, 48, null);
        }

        @JvmStatic
        public final <T> JsonSchema<List<T>> array(JsonSchema<T> items, String str, boolean z, String str2, Integer num) {
            Intrinsics.checkNotNullParameter(items, "items");
            return array$default(this, items, str, z, str2, num, null, 32, null);
        }

        @JvmStatic
        public final JsonSchema<Boolean> bool() {
            return bool$default(this, null, false, null, 7, null);
        }

        @JvmStatic
        public final JsonSchema<Boolean> bool(String str) {
            return bool$default(this, str, false, null, 6, null);
        }

        @JvmStatic
        public final JsonSchema<Boolean> bool(String str, boolean z) {
            return bool$default(this, str, z, null, 4, null);
        }

        @JvmStatic
        public final JsonSchema<String> enumeration(List<String> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            return enumeration$default(this, values, null, false, null, 14, null);
        }

        @JvmStatic
        public final JsonSchema<String> enumeration(List<String> values, String str) {
            Intrinsics.checkNotNullParameter(values, "values");
            return enumeration$default(this, values, str, false, null, 12, null);
        }

        @JvmStatic
        public final JsonSchema<String> enumeration(List<String> values, String str, boolean z) {
            Intrinsics.checkNotNullParameter(values, "values");
            return enumeration$default(this, values, str, z, null, 8, null);
        }

        @JvmStatic
        public final <T> JsonSchema<T> enumeration(List<String> values, KClass<T> clazz) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return enumeration$default(this, values, clazz, null, false, null, 28, null);
        }

        @JvmStatic
        public final <T> JsonSchema<T> enumeration(List<String> values, KClass<T> clazz, String str) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return enumeration$default(this, values, clazz, str, false, null, 24, null);
        }

        @JvmStatic
        public final <T> JsonSchema<T> enumeration(List<String> values, KClass<T> clazz, String str, boolean z) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return enumeration$default(this, values, clazz, str, z, null, 16, null);
        }

        @JvmStatic
        public final JsonSchema<Double> numDouble() {
            return numDouble$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final JsonSchema<Double> numDouble(String str) {
            return numDouble$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final JsonSchema<Double> numDouble(String str, boolean z) {
            return numDouble$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final JsonSchema<Double> numDouble(String str, boolean z, String str2) {
            return numDouble$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final JsonSchema<Double> numDouble(String str, boolean z, String str2, Double d) {
            return numDouble$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final JsonSchema<Float> numFloat() {
            return numFloat$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final JsonSchema<Float> numFloat(String str) {
            return numFloat$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final JsonSchema<Float> numFloat(String str, boolean z) {
            return numFloat$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final JsonSchema<Float> numFloat(String str, boolean z, String str2) {
            return numFloat$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final JsonSchema<Float> numFloat(String str, boolean z, String str2, Double d) {
            return numFloat$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final JsonSchema<Integer> numInt() {
            return numInt$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final JsonSchema<Integer> numInt(String str) {
            return numInt$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final JsonSchema<Integer> numInt(String str, boolean z) {
            return numInt$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final JsonSchema<Integer> numInt(String str, boolean z, String str2) {
            return numInt$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final JsonSchema<Integer> numInt(String str, boolean z, String str2, Double d) {
            return numInt$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final JsonSchema<Long> numLong() {
            return numLong$default(this, null, false, null, null, null, 31, null);
        }

        @JvmStatic
        public final JsonSchema<Long> numLong(String str) {
            return numLong$default(this, str, false, null, null, null, 30, null);
        }

        @JvmStatic
        public final JsonSchema<Long> numLong(String str, boolean z) {
            return numLong$default(this, str, z, null, null, null, 28, null);
        }

        @JvmStatic
        public final JsonSchema<Long> numLong(String str, boolean z, String str2) {
            return numLong$default(this, str, z, str2, null, null, 24, null);
        }

        @JvmStatic
        public final JsonSchema<Long> numLong(String str, boolean z, String str2, Double d) {
            return numLong$default(this, str, z, str2, d, null, 16, null);
        }

        @JvmStatic
        public final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> properties) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            return obj$default(this, properties, null, null, false, null, 30, null);
        }

        @JvmStatic
        public final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> properties, List<String> optionalProperties) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, optionalProperties, null, false, null, 28, null);
        }

        @JvmStatic
        public final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> properties, List<String> optionalProperties, String str) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, optionalProperties, str, false, null, 24, null);
        }

        @JvmStatic
        public final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> properties, List<String> optionalProperties, String str, boolean z) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, optionalProperties, str, z, null, 16, null);
        }

        @JvmStatic
        public final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> properties, KClass<T> clazz) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return obj$default(this, properties, clazz, null, null, false, null, 60, null);
        }

        @JvmStatic
        public final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> properties, KClass<T> clazz, List<String> optionalProperties) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, clazz, optionalProperties, null, false, null, 56, null);
        }

        @JvmStatic
        public final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> properties, KClass<T> clazz, List<String> optionalProperties, String str) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, clazz, optionalProperties, str, false, null, 48, null);
        }

        @JvmStatic
        public final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> properties, KClass<T> clazz, List<String> optionalProperties, String str, boolean z) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            return obj$default(this, properties, clazz, optionalProperties, str, z, null, 32, null);
        }

        @JvmStatic
        public final JsonSchema<String> string() {
            return string$default(this, null, false, null, null, 15, null);
        }

        @JvmStatic
        public final JsonSchema<String> string(String str) {
            return string$default(this, str, false, null, null, 14, null);
        }

        @JvmStatic
        public final JsonSchema<String> string(String str, boolean z) {
            return string$default(this, str, z, null, null, 12, null);
        }

        @JvmStatic
        public final JsonSchema<String> string(String str, boolean z, StringFormat stringFormat) {
            return string$default(this, str, z, stringFormat, null, 8, null);
        }

        private Companion() {
        }

        public static /* synthetic */ JsonSchema bool$default(Companion companion, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.bool(str, z, str2);
        }

        @JvmStatic
        public final JsonSchema<Boolean> bool(String description, boolean nullable, String title) {
            return new JsonSchema<>("BOOLEAN", Reflection.getOrCreateKotlinClass(Boolean.TYPE), description, null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, null, null, null, 32232, null);
        }

        public static /* synthetic */ JsonSchema numInt$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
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
        public final JsonSchema<Integer> numInt(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new JsonSchema<>("INTEGER", Reflection.getOrCreateKotlinClass(Integer.class), description, "int32", Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 19936, null);
        }

        public static /* synthetic */ JsonSchema numLong$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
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
        public final JsonSchema<Long> numLong(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new JsonSchema<>("INTEGER", Reflection.getOrCreateKotlinClass(Long.TYPE), description, null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 19944, null);
        }

        public static /* synthetic */ JsonSchema numDouble$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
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
        public final JsonSchema<Double> numDouble(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new JsonSchema<>("NUMBER", Reflection.getOrCreateKotlinClass(Double.TYPE), description, null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 19944, null);
        }

        public static /* synthetic */ JsonSchema numFloat$default(Companion companion, String str, boolean z, String str2, Double d, Double d2, int i, Object obj) {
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
        public final JsonSchema<Float> numFloat(String description, boolean nullable, String title, Double minimum, Double maximum) {
            return new JsonSchema<>("NUMBER", Reflection.getOrCreateKotlinClass(Float.TYPE), description, "float", Boolean.valueOf(nullable), null, null, null, null, title, null, null, minimum, maximum, null, 19936, null);
        }

        public static /* synthetic */ JsonSchema string$default(Companion companion, String str, boolean z, StringFormat stringFormat, String str2, int i, Object obj) {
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
            return companion.string(str, z, stringFormat, str2);
        }

        @JvmStatic
        public final JsonSchema<String> string(String description, boolean nullable, StringFormat format, String title) {
            return new JsonSchema<>("STRING", Reflection.getOrCreateKotlinClass(String.class), description, format != null ? format.getValue() : null, Boolean.valueOf(nullable), null, null, null, null, title, null, null, null, null, null, 32224, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JsonSchema obj$default(Companion companion, Map map, List list, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                list = CollectionsKt.emptyList();
            }
            List list2 = list;
            String str3 = (i & 4) != 0 ? null : str;
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.obj((Map<String, ? extends JsonSchema<?>>) map, (List<String>) list2, str3, z, (i & 16) != 0 ? null : str2);
        }

        @JvmStatic
        public final JsonSchema<JsonObject> obj(Map<String, ? extends JsonSchema<?>> properties, List<String> optionalProperties, String description, boolean nullable, String title) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            if (!properties.keySet().containsAll(optionalProperties)) {
                throw new IllegalArgumentException("All optional properties must be present in properties. Missing: " + CollectionsKt.minus((Iterable) optionalProperties, (Iterable) properties.keySet()));
            }
            return new JsonSchema<>("OBJECT", Reflection.getOrCreateKotlinClass(JsonObject.class), description, null, Boolean.valueOf(nullable), null, properties, CollectionsKt.toList(SetsKt.minus((Set) properties.keySet(), (Iterable) CollectionsKt.toSet(optionalProperties))), null, title, null, null, null, null, null, 32040, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JsonSchema obj$default(Companion companion, Map map, KClass kClass, List list, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            List list2 = list;
            String str3 = (i & 8) != 0 ? null : str;
            if ((i & 16) != 0) {
                z = false;
            }
            return companion.obj(map, kClass, list2, str3, z, (i & 32) != 0 ? null : str2);
        }

        @JvmStatic
        public final <T> JsonSchema<T> obj(Map<String, ? extends JsonSchema<?>> properties, KClass<T> clazz, List<String> optionalProperties, String description, boolean nullable, String title) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(optionalProperties, "optionalProperties");
            if (!properties.keySet().containsAll(optionalProperties)) {
                throw new IllegalArgumentException("All optional properties must be present in properties. Missing: " + CollectionsKt.minus((Iterable) optionalProperties, (Iterable) properties.keySet()));
            }
            return new JsonSchema<>("OBJECT", clazz, description, null, Boolean.valueOf(nullable), null, properties, CollectionsKt.toList(SetsKt.minus((Set) properties.keySet(), (Iterable) CollectionsKt.toSet(optionalProperties))), null, title, null, null, null, null, null, 32040, null);
        }

        public static /* synthetic */ JsonSchema array$default(Companion companion, JsonSchema jsonSchema, String str, boolean z, String str2, Integer num, Integer num2, int i, Object obj) {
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
            return companion.array(jsonSchema, str, z, str2, num, num2);
        }

        @JvmStatic
        public final <T> JsonSchema<List<T>> array(JsonSchema<T> items, String description, boolean nullable, String title, Integer minItems, Integer maxItems) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new JsonSchema<>("ARRAY", Reflection.getOrCreateKotlinClass(List.class), description, null, Boolean.valueOf(nullable), null, null, null, items, title, minItems, maxItems, null, null, null, 28904, null);
        }

        public static /* synthetic */ JsonSchema enumeration$default(Companion companion, List list, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            return companion.enumeration((List<String>) list, str, z, str2);
        }

        @JvmStatic
        public final JsonSchema<String> enumeration(List<String> values, String description, boolean nullable, String title) {
            Intrinsics.checkNotNullParameter(values, "values");
            return new JsonSchema<>("STRING", Reflection.getOrCreateKotlinClass(String.class), description, "enum", Boolean.valueOf(nullable), values, null, null, null, title, null, null, null, null, null, 32192, null);
        }

        public static /* synthetic */ JsonSchema enumeration$default(Companion companion, List list, KClass kClass, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            if ((i & 16) != 0) {
                str2 = null;
            }
            return companion.enumeration(list, kClass, str, z, str2);
        }

        @JvmStatic
        public final <T> JsonSchema<T> enumeration(List<String> values, KClass<T> clazz, String description, boolean nullable, String title) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new JsonSchema<>("STRING", clazz, description, "enum", Boolean.valueOf(nullable), values, null, null, null, title, null, null, null, null, null, 32192, null);
        }

        @JvmStatic
        public final JsonSchema<String> anyOf(List<? extends JsonSchema<?>> schemas) {
            Intrinsics.checkNotNullParameter(schemas, "schemas");
            return new JsonSchema<>("ANYOF", Reflection.getOrCreateKotlinClass(String.class), null, null, null, null, null, null, null, null, null, null, null, null, schemas, 16380, null);
        }
    }

    public final Schema.InternalJson toInternalJson$com_google_firebase_ai_logic_firebase_ai() {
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
            Map<String, JsonSchema<?>> map = this.properties;
            if (map != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap3.put(entry.getKey(), ((JsonSchema) entry.getValue()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
                }
                linkedHashMap2 = linkedHashMap3;
            } else {
                linkedHashMap2 = null;
            }
            List<String> list2 = this.required;
            JsonSchema<?> jsonSchema = this.items;
            Schema.InternalJson internalJson$com_google_firebase_ai_logic_firebase_ai = jsonSchema != null ? jsonSchema.toInternalJson$com_google_firebase_ai_logic_firebase_ai() : null;
            String str4 = this.title;
            Integer num = this.minItems;
            Integer num2 = this.maxItems;
            List<JsonSchema<?>> list3 = this.anyOf;
            if (list3 != null) {
                List<JsonSchema<?>> list4 = list3;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((JsonSchema) it2.next()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
                }
                arrayList = arrayList2;
            }
            return new Schema.InternalJsonNullable(listListOf, str3, str2, listBuild, linkedHashMap2, list2, internalJson$com_google_firebase_ai_logic_firebase_ai, str4, num, num2, d3, d4, arrayList);
        }
        String str5 = str2;
        String str6 = this.description;
        List<String> list5 = this.enum;
        Map<String, JsonSchema<?>> map2 = this.properties;
        if (map2 != null) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
            Iterator<T> it3 = map2.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                linkedHashMap4.put(entry2.getKey(), ((JsonSchema) entry2.getValue()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
            }
            linkedHashMap = linkedHashMap4;
        } else {
            linkedHashMap = null;
        }
        List<String> list6 = this.required;
        JsonSchema<?> jsonSchema2 = this.items;
        Schema.InternalJson internalJson$com_google_firebase_ai_logic_firebase_ai2 = jsonSchema2 != null ? jsonSchema2.toInternalJson$com_google_firebase_ai_logic_firebase_ai() : null;
        String str7 = this.title;
        Integer num3 = this.minItems;
        Integer num4 = this.maxItems;
        List<JsonSchema<?>> list7 = this.anyOf;
        if (list7 != null) {
            List<JsonSchema<?>> list8 = list7;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
            Iterator<T> it4 = list8.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((JsonSchema) it4.next()).toInternalJson$com_google_firebase_ai_logic_firebase_ai());
            }
            arrayList = arrayList3;
        }
        return new Schema.InternalJsonNonNull(str, str6, str5, list5, linkedHashMap, list6, internalJson$com_google_firebase_ai_logic_firebase_ai2, str7, num3, num4, d3, d4, arrayList);
    }
}
