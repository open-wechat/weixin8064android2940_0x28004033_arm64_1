package zm4;

import gp3.j;

/* loaded from: classes6.dex */
public class c extends j {

    /* renamed from: d */
    public final int f446327d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "shoulduseupdatablemsg", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "shouldusechattoolmsg", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "updatablemsgcontent", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "updatablemsgcontentcolor", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "subscribeentrycontent", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "subscribeentrybuttonwording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "subscribeconfirmedcontent", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "expiredsubscribewording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "updatablemsgstate", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "updatablemsgperiod", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "updatablemsgtype", "", 2, false, null)});
        this.f446327d = iAppendAttrs;
        super.set__serialName("WaUpdatableMsgInfoV3");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, null, null, null, null, null, null, 1, 10, 0});
    }

    public int k() {
        return super.getInteger(this.f446327d + 1);
    }

    public int m() {
        return super.getInteger(this.f446327d + 0);
    }
}
