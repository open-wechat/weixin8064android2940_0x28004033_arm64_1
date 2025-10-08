package yz1;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440665d;

    public j0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "clean_url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pagedesc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pagethumb_url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pagetitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "opencache", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "contentattr", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "canvasPageXml", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "extraparam", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "wsVideoFlowXml", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "forwardflag", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "excerptlist", "excerptitem", 8, true, j.class, null), com.tencent.mm.protobuf.j.d(0, "appmsgshareitem", "", 8, false, l0.class, null)});
        this.f440665d = iAppendAttrs;
        super.set__serialName("weburlitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", 0, 0, "", "", "", 0, new LinkedList(), null});
    }

    public String A() {
        return super.getString(this.f440665d + 5);
    }

    public String B() {
        return super.getString(this.f440665d + 10);
    }

    public void C(String str) {
        super.set(this.f440665d + 8, str);
    }

    public void D(String str) {
        super.set(this.f440665d + 0, str);
    }

    public void E(int i16) {
        super.set(this.f440665d + 7, Integer.valueOf(i16));
    }

    public void G(String str) {
        super.set(this.f440665d + 4, str);
    }

    public void H(String str) {
        super.set(this.f440665d + 9, str);
    }

    public void J(int i16) {
        super.set(this.f440665d + 11, Integer.valueOf(i16));
    }

    public void K(l0 l0Var) {
        super.set(this.f440665d + 13, l0Var);
    }

    public void L(int i16) {
        super.set(this.f440665d + 6, Integer.valueOf(i16));
    }

    public void M(String str) {
        super.set(this.f440665d + 1, str);
    }

    public void O(String str) {
        super.set(this.f440665d + 2, str);
    }

    public void P(String str) {
        super.set(this.f440665d + 3, str);
    }

    public void Q(String str) {
        super.set(this.f440665d + 5, str);
    }

    public void R(String str) {
        super.set(this.f440665d + 10, str);
    }

    public String k() {
        return super.getString(this.f440665d + 8);
    }

    public String m() {
        return super.getString(this.f440665d + 0);
    }

    public int o() {
        return super.getInteger(this.f440665d + 7);
    }

    public LinkedList p() {
        return super.getLinkedList(this.f440665d + 12);
    }

    public String r() {
        return super.getString(this.f440665d + 4);
    }

    public String s() {
        return super.getString(this.f440665d + 9);
    }

    public int t() {
        return super.getInteger(this.f440665d + 11);
    }

    public l0 u() {
        return (l0) super.getCustom(this.f440665d + 13);
    }

    public int w() {
        return super.getInteger(this.f440665d + 6);
    }

    public String x() {
        return super.getString(this.f440665d + 1);
    }

    public String y() {
        return super.getString(this.f440665d + 2);
    }

    public String z() {
        return super.getString(this.f440665d + 3);
    }
}
