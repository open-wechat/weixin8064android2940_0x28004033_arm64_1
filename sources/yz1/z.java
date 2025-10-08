package yz1;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class z extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440680d;

    public z() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "datalist", "dataitem", 8, true, d.class, null), com.tencent.mm.protobuf.j.e(0, "favlocalid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "noteauthor", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "noteeditor", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "editusr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "edittime", "", 3, false, null)});
        this.f440680d = iAppendAttrs;
        super.set__serialName("noteinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new LinkedList(), "", "", "", "", 0L});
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
        return super.getLinkedList(this.f440680d + 0);
    }

    public long m() {
        return super.getLong(this.f440680d + 5);
    }

    public String o() {
        return super.getString(this.f440680d + 1);
    }

    public String p() {
        return super.getString(this.f440680d + 2);
    }

    public String r() {
        return super.getString(this.f440680d + 3);
    }

    public void s(long j16) {
        super.set(this.f440680d + 5, Long.valueOf(j16));
    }

    public void t(String str) {
        super.set(this.f440680d + 4, str);
    }

    public void u(String str) {
        super.set(this.f440680d + 1, str);
    }

    public void w(String str) {
        super.set(this.f440680d + 2, str);
    }

    public void x(String str) {
        super.set(this.f440680d + 3, str);
    }
}
