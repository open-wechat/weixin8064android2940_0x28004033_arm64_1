package ym4;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public class a extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f437851d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "canvasPageXml", "", 1, false, null)});
        this.f437851d = iAppendAttrs;
        super.set__serialName("AppMsgCanvasPageItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{""});
    }

    public String k() {
        return super.getString(this.f437851d + 0);
    }

    @Override // gp3.k
    public boolean processXmlValueUseCData(Object value, String tagName, String itemTagName, boolean z16) {
        o.g(value, "value");
        o.g(tagName, "tagName");
        o.g(itemTagName, "itemTagName");
        return true;
    }
}
