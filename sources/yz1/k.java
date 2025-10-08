package yz1;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440666d;

    public k() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "edittime", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "editusr", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "remark", "", 8, false, c0.class, null), com.tencent.mm.protobuf.j.e(0, "ctrlflag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, ProviderConstants.API_COLNAME_FEATURE_VERSION, "", 2, false, null), com.tencent.mm.protobuf.j.d(0, oa.b.SOURCE, "", 8, false, d0.class, null), com.tencent.mm.protobuf.j.d(0, "datalist", "dataitem", 8, true, d.class, null), com.tencent.mm.protobuf.j.d(0, "locitem", "", 8, false, w.class, null), com.tencent.mm.protobuf.j.d(0, "productitem", "", 8, false, a0.class, null), com.tencent.mm.protobuf.j.d(0, "tvitem", "", 8, false, h0.class, null), com.tencent.mm.protobuf.j.d(0, "noteinfo", "", 8, false, y.class, null), com.tencent.mm.protobuf.j.d(0, "appbranditem", "", 8, false, a.class, null), com.tencent.mm.protobuf.j.d(0, "finderFeed", "", 8, false, dn4.l.class, null), com.tencent.mm.protobuf.j.d(0, "weburlitem", "", 8, false, j0.class, null), com.tencent.mm.protobuf.j.e(0, "taglist", "tag", 1, true, null), com.tencent.mm.protobuf.j.e(0, "tagidlist", "tagid", 2, true, null), com.tencent.mm.protobuf.j.d(0, "liteappitem", "", 8, false, v.class, null), com.tencent.mm.protobuf.j.e(0, "recommendtaglist", "tag", 1, true, null), com.tencent.mm.protobuf.j.d(0, "finderCollection", "", 8, false, l.class, null)});
        this.f440666d = iAppendAttrs;
        super.set__serialName("favitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", 0L, "", null, 0, 0, null, new LinkedList(), null, null, null, null, null, null, null, new LinkedList(), new LinkedList(), null, new LinkedList(), null});
    }

    public LinkedList A() {
        return super.getLinkedList(this.f440666d + 20);
    }

    public c0 B() {
        return (c0) super.getCustom(this.f440666d + 5);
    }

    public d0 C() {
        return (d0) super.getCustom(this.f440666d + 8);
    }

    public LinkedList D() {
        return super.getLinkedList(this.f440666d + 18);
    }

    public LinkedList E() {
        return super.getLinkedList(this.f440666d + 17);
    }

    public h0 G() {
        return (h0) super.getCustom(this.f440666d + 12);
    }

    public j0 H() {
        return (j0) super.getCustom(this.f440666d + 16);
    }

    public int J() {
        return super.getInteger(this.f440666d + 7);
    }

    public void K(a aVar) {
        super.set(this.f440666d + 14, aVar);
    }

    public void L(int i16) {
        super.set(this.f440666d + 6, Integer.valueOf(i16));
    }

    public void M(String str) {
        super.set(this.f440666d + 2, str);
    }

    public void O(long j16) {
        super.set(this.f440666d + 3, Long.valueOf(j16));
    }

    public void P(String str) {
        super.set(this.f440666d + 4, str);
    }

    public void Q(l lVar) {
        super.set(this.f440666d + 21, lVar);
    }

    public void R(dn4.l lVar) {
        super.set(this.f440666d + 15, lVar);
    }

    public void S(v vVar) {
        super.set(this.f440666d + 19, vVar);
    }

    public void U(w wVar) {
        super.set(this.f440666d + 10, wVar);
    }

    public void W(y yVar) {
        super.set(this.f440666d + 13, yVar);
    }

    public void X(a0 a0Var) {
        super.set(this.f440666d + 11, a0Var);
    }

    public void Y(c0 c0Var) {
        super.set(this.f440666d + 5, c0Var);
    }

    public void Z(d0 d0Var) {
        super.set(this.f440666d + 8, d0Var);
    }

    public void a0(String str) {
        super.set(this.f440666d + 1, str);
    }

    public void b0(h0 h0Var) {
        super.set(this.f440666d + 12, h0Var);
    }

    public void c0(int i16) {
        super.set(this.f440666d + 0, Integer.valueOf(i16));
    }

    public void d0(j0 j0Var) {
        super.set(this.f440666d + 16, j0Var);
    }

    public void e0(int i16) {
        super.set(this.f440666d + 7, Integer.valueOf(i16));
    }

    public String getTitle() {
        return super.getString(this.f440666d + 1);
    }

    public int getType() {
        return super.getInteger(this.f440666d + 0);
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

    public a k() {
        return (a) super.getCustom(this.f440666d + 14);
    }

    public int m() {
        return super.getInteger(this.f440666d + 6);
    }

    public LinkedList o() {
        return super.getLinkedList(this.f440666d + 9);
    }

    public String p() {
        return super.getString(this.f440666d + 2);
    }

    @Override // gp3.k
    public String processXmlValue(Object value, String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        return kotlin.jvm.internal.o.b(tagName, "finderFeed") ? value.toString() : super.processXmlValue(value, tagName, itemTagName, z16);
    }

    public long r() {
        return super.getLong(this.f440666d + 3);
    }

    public String s() {
        return super.getString(this.f440666d + 4);
    }

    public l t() {
        return (l) super.getCustom(this.f440666d + 21);
    }

    public dn4.l u() {
        return (dn4.l) super.getCustom(this.f440666d + 15);
    }

    public v w() {
        return (v) super.getCustom(this.f440666d + 19);
    }

    public w x() {
        return (w) super.getCustom(this.f440666d + 10);
    }

    public y y() {
        return (y) super.getCustom(this.f440666d + 13);
    }

    public a0 z() {
        return (a0) super.getCustom(this.f440666d + 11);
    }
}
