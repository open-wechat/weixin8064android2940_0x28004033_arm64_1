package ym4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gl.d4;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public class j extends gp3.j {

    /* renamed from: d */
    public final int f437858d;

    public j() {
        int iAppendAttrs = appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "sdkver", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "des", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "action", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "content", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "url", "", 1, false, null)});
        this.f437858d = iAppendAttrs;
        set__serialName("appmsg");
        set__xmlPrefixTag("msg");
        set__trim(true);
        replaceDefault(iAppendAttrs, new Object[]{"", 0, "", "", "", "", 0, 0, "", ""});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        o.g(fieldSerializeName, "fieldSerializeName");
        if (o.b(fieldSerializeName, FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            return false;
        }
        return super.checkValueSkip(fieldSerializeName, obj, z16);
    }
}
