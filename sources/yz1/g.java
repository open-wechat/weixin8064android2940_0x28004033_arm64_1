package yz1;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class g extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440659d;

    public g() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdn_thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdn_thumbkey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumb_fullmd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumb_size", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "favusername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "favcreatetime", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "datalist", "dataitem", 8, true, d.class, null), com.tencent.mm.protobuf.j.e(0, "edittime", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "editusr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isChatRoom", "", 2, false, null)});
        this.f440659d = iAppendAttrs;
        super.set__serialName("recordinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", 0L, "", "", new LinkedList(), 0L, "", 0});
    }

    @Override // gp3.k
    public boolean isXmlListNeedCountAttr(String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (kotlin.jvm.internal.o.b(tagName, "datalist")) {
            return true;
        }
        return super.isXmlListNeedCountAttr(tagName, itemTagName, z16);
    }

    public LinkedList k() {
        return super.getLinkedList(this.f440659d + 8);
    }
}
