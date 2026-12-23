package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonWriter;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
final class MoshiRequestBodyConverter<T> implements Converter<T, RequestBody> {
    static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private final JsonAdapter<T> adapter;
    private final boolean streaming;

    MoshiRequestBodyConverter(JsonAdapter<T> jsonAdapter, boolean z) {
        this.adapter = jsonAdapter;
        this.streaming = z;
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T t) throws IOException {
        if (this.streaming) {
            return new MoshiStreamingRequestBody(this.adapter, t);
        }
        Buffer buffer = new Buffer();
        this.adapter.toJson(JsonWriter.of(buffer), t);
        return RequestBody.create(MEDIA_TYPE, buffer.readByteString());
    }
}
