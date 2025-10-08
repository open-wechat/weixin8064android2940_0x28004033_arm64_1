package yz1;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes15.dex */
public class l extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440667d;

    public l() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "feedCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "collectionTopicType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "paidCollectionType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.PRICE, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "collectionId", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "thumbUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "collectionDesc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authorUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatarURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authIconURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authIconType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "sourceCommentScene", "", 2, false, null)});
        this.f440667d = iAppendAttrs;
        super.set__serialName("finderCollection");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, 0, 0, "", 0L, "", "", "", "", "", "", 0, 0});
    }

    public void A(String str) {
        super.set(this.f440667d + 7, str);
    }

    public void B(long j16) {
        super.set(this.f440667d + 5, Long.valueOf(j16));
    }

    public void C(int i16) {
        super.set(this.f440667d + 1, Integer.valueOf(i16));
    }

    public void D(int i16) {
        super.set(this.f440667d + 0, Integer.valueOf(i16));
    }

    public void E(String str) {
        super.set(this.f440667d + 9, str);
    }

    public void G(int i16) {
        super.set(this.f440667d + 2, Integer.valueOf(i16));
    }

    public void H(int i16) {
        super.set(this.f440667d + 3, Integer.valueOf(i16));
    }

    public void J(int i16) {
        super.set(this.f440667d + 13, Integer.valueOf(i16));
    }

    public void K(String str) {
        super.set(this.f440667d + 6, str);
    }

    public void L(String str) {
        super.set(this.f440667d + 4, str);
    }

    public int getAuthIconType() {
        return super.getInteger(this.f440667d + 12);
    }

    public int getFeedCount() {
        return super.getInteger(this.f440667d + 0);
    }

    public String getNickname() {
        return super.getString(this.f440667d + 9);
    }

    public int getPrice() {
        return super.getInteger(this.f440667d + 3);
    }

    public String getThumbUrl() {
        return super.getString(this.f440667d + 6);
    }

    public String getTitle() {
        return super.getString(this.f440667d + 4);
    }

    public String k() {
        return super.getString(this.f440667d + 11);
    }

    public String m() {
        return super.getString(this.f440667d + 8);
    }

    public String o() {
        return super.getString(this.f440667d + 10);
    }

    public String p() {
        return super.getString(this.f440667d + 7);
    }

    public long r() {
        return super.getLong(this.f440667d + 5);
    }

    public int s() {
        return super.getInteger(this.f440667d + 1);
    }

    public int t() {
        return super.getInteger(this.f440667d + 2);
    }

    public int u() {
        return super.getInteger(this.f440667d + 13);
    }

    public void w(int i16) {
        super.set(this.f440667d + 12, Integer.valueOf(i16));
    }

    public void x(String str) {
        super.set(this.f440667d + 11, str);
    }

    public void y(String str) {
        super.set(this.f440667d + 8, str);
    }

    public void z(String str) {
        super.set(this.f440667d + 10, str);
    }
}
