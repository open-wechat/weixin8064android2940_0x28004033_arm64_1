package zd2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ps;
import wq4.rz3;
import wq4.sz3;
import wq4.uz3;

/* loaded from: classes3.dex */
public final class x6 extends e {

    /* renamed from: f, reason: collision with root package name */
    public final LiveMutableData f444332f;

    /* renamed from: g, reason: collision with root package name */
    public final LiveMutableData f444333g;

    /* renamed from: h, reason: collision with root package name */
    public int f444334h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f444335i;

    /* renamed from: m, reason: collision with root package name */
    public final LiveMutableData f444336m;

    /* renamed from: n, reason: collision with root package name */
    public final LiveMutableData f444337n;

    /* renamed from: o, reason: collision with root package name */
    public final LiveMutableData f444338o;

    /* renamed from: p, reason: collision with root package name */
    public final LiveMutableData f444339p;

    /* renamed from: q, reason: collision with root package name */
    public final LiveMutableData f444340q;

    /* renamed from: r, reason: collision with root package name */
    public int f444341r;

    /* renamed from: s, reason: collision with root package name */
    public String f444342s;

    /* renamed from: t, reason: collision with root package name */
    public String f444343t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444332f = new LiveMutableData();
        this.f444333g = new LiveMutableData();
        this.f444335i = new LinkedList();
        this.f444336m = new LiveMutableData();
        this.f444337n = new LiveMutableData();
        this.f444338o = new LiveMutableData();
        this.f444339p = new LiveMutableData();
        this.f444340q = new LiveMutableData();
    }

    public final String A3() {
        String str;
        LinkedList linkedList = this.f444335i;
        return (linkedList.size() <= 0 || this.f444334h >= linkedList.size() || (str = ((sz3) linkedList.get(this.f444334h)).f410319e) == null) ? "" : str;
    }

    public final boolean B3() {
        return this.f444335i.size() > 0;
    }

    public final void C3(uz3 liveSdkParam) {
        kotlin.jvm.internal.o.g(liveSdkParam, "liveSdkParam");
        LinkedList channel_params_desc = liveSdkParam.f412117g;
        kotlin.jvm.internal.o.f(channel_params_desc, "channel_params_desc");
        this.f444335i = channel_params_desc;
        Iterator it = channel_params_desc.iterator();
        while (it.hasNext()) {
            rz3 rz3Var = ((sz3) it.next()).f410318d;
            rz3 rz3Var2 = liveSdkParam.f412116f;
            int i16 = rz3Var2.S;
            this.f444341r = i16;
            rz3Var.S = i16;
            rz3Var.T = rz3Var2.T;
            this.f444342s = rz3Var2.T;
            rz3Var.U = rz3Var2.U;
            this.f444343t = rz3Var2.U;
        }
    }

    public final void D3(vh0.g liveRoomInfo) {
        kotlin.jvm.internal.o.g(liveRoomInfo, "liveRoomInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamSlice", "updateCurLiveRoomInfo currentPosition: " + this.f444334h + " size: " + this.f444335i.size(), null);
        if (this.f444334h >= this.f444335i.size()) {
            return;
        }
        HashMap map = new HashMap();
        Object obj = this.f444335i.get(this.f444334h);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sz3 sz3Var = (sz3) obj;
        LinkedList<ps> linkedList = sz3Var.f410318d.f409431m;
        if (linkedList != null) {
            for (ps psVar : linkedList) {
                Integer numValueOf = Integer.valueOf(psVar.f407594f);
                String str = psVar.f407593e;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                int i16 = psVar.f407598m;
                String str3 = psVar.f407599n;
                String str4 = psVar.f407601p;
                if (str4 != null) {
                    str2 = str4;
                }
                map.put(numValueOf, new vh0.r(str, i16, str3, str2));
            }
        }
        liveRoomInfo.f381691k = map;
        rz3 channel_params = sz3Var.f410318d;
        kotlin.jvm.internal.o.f(channel_params, "channel_params");
        liveRoomInfo.f381695o = channel_params;
        liveRoomInfo.f381694n = sz3Var.f410318d.f409447v;
        ((f6) business(f6.class)).f443777f = ah0.v.y(liveRoomInfo.f381694n, 2);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f444338o.postValue(0);
    }
}
