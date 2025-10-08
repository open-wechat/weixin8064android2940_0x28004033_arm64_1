package yz1;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class v extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440676d;

    public v() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "fallbackurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "subtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "bizId", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "des", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "jumptype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "mediatype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "subtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "query", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pagepath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, WxaLiteAppInfo.KEY_PAGE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isTransparent", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "forbidForward", "", 7, false, null), com.tencent.mm.protobuf.j.d(0, "excerptlist", "excerptitem", 8, true, j.class, null)});
        this.f440676d = iAppendAttrs;
        super.set__serialName("liteappitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        LinkedList linkedList = new LinkedList();
        Boolean bool = Boolean.FALSE;
        super.replaceDefault(iAppendAttrs, new Object[]{"", -1, -1, "", "", "", -1, -1, -1, "", "", "", "", "", "", "", bool, bool, linkedList});
    }

    public boolean A() {
        return super.getBoolean(this.f440676d + 16);
    }

    public void B(String str) {
        super.set(this.f440676d + 12, str);
    }

    public void C(int i16) {
        super.set(this.f440676d + 1, Integer.valueOf(i16));
    }

    public void D(String str) {
        super.set(this.f440676d + 4, str);
    }

    public void E(boolean z16) {
        super.set(this.f440676d + 17, Boolean.valueOf(z16));
    }

    public void G(int i16) {
        super.set(this.f440676d + 6, Integer.valueOf(i16));
    }

    public void H(int i16) {
        super.set(this.f440676d + 7, Integer.valueOf(i16));
    }

    public void J(String str) {
        super.set(this.f440676d + 3, str);
    }

    public void K(String str) {
        super.set(this.f440676d + 10, str);
    }

    public void L(String str) {
        super.set(this.f440676d + 9, str);
    }

    public void M(String str) {
        super.set(this.f440676d + 14, str);
    }

    public void O(String str) {
        super.set(this.f440676d + 5, str);
    }

    public void P(boolean z16) {
        super.set(this.f440676d + 16, Boolean.valueOf(z16));
    }

    public void Q(String str) {
        super.set(this.f440676d + 0, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r3.equals("appId") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3.equals(com.tencent.liteapp.storage.WxaLiteAppInfo.KEY_PAGE) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r3.equals("thumbUrl") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r3.equals("bizId") == false) goto L18;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // gp3.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean checkValueSkip(java.lang.String r3, java.lang.Object r4, boolean r5) {
        /*
            r2 = this;
            java.lang.String r0 = "fieldSerializeName"
            kotlin.jvm.internal.o.g(r3, r0)
            int r0 = r3.hashCode()
            r1 = 1
            switch(r0) {
                case 3433103: goto L2a;
                case 93028124: goto L21;
                case 93752718: goto L18;
                case 1566917561: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L34
        Le:
            java.lang.String r0 = "thumbUrl"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L34
            goto L33
        L18:
            java.lang.String r0 = "bizId"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L33
            goto L34
        L21:
            java.lang.String r0 = "appId"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L33
            goto L34
        L2a:
            java.lang.String r0 = "page"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L33
            goto L34
        L33:
            return r1
        L34:
            java.lang.String r0 = "subtype"
            boolean r0 = kotlin.jvm.internal.o.b(r3, r0)
            if (r0 == 0) goto L58
            if (r4 == 0) goto L57
            r3 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r5 = kotlin.jvm.internal.o.b(r4, r5)
            if (r5 != 0) goto L57
            r5 = -1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 == 0) goto L56
            goto L57
        L56:
            r1 = r3
        L57:
            return r1
        L58:
            boolean r3 = super.checkValueSkip(r3, r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yz1.v.checkValueSkip(java.lang.String, java.lang.Object, boolean):boolean");
    }

    public String getAppId() {
        return super.getString(this.f440676d + 12);
    }

    public int getMediaType() {
        return super.getInteger(this.f440676d + 7);
    }

    public String getNickName() {
        return super.getString(this.f440676d + 3);
    }

    public String getThumbUrl() {
        return super.getString(this.f440676d + 14);
    }

    public String getTitle() {
        return super.getString(this.f440676d + 5);
    }

    public String getUrl() {
        return super.getString(this.f440676d + 0);
    }

    public int k() {
        return super.getInteger(this.f440676d + 1);
    }

    public String m() {
        return super.getString(this.f440676d + 4);
    }

    public LinkedList o() {
        return super.getLinkedList(this.f440676d + 18);
    }

    public String p() {
        return super.getString(this.f440676d + 13);
    }

    public int r() {
        return super.getInteger(this.f440676d + 2);
    }

    public int s() {
        return super.getInteger(this.f440676d + 8);
    }

    public String t() {
        return super.getString(this.f440676d + 11);
    }

    public String u() {
        return super.getString(this.f440676d + 15);
    }

    public boolean w() {
        return super.getBoolean(this.f440676d + 17);
    }

    public int x() {
        return super.getInteger(this.f440676d + 6);
    }

    public String y() {
        return super.getString(this.f440676d + 10);
    }

    public String z() {
        return super.getString(this.f440676d + 9);
    }
}
