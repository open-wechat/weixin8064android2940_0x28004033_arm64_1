package zd2;

import android.util.Base64;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import nt0.kc;
import wq4.ay1;
import wq4.fm6;
import wq4.hu1;
import wq4.jp1;
import wq4.jx3;
import wq4.o60;
import wq4.or0;
import wq4.tz3;
import wq4.u52;
import wq4.uz3;
import wq4.vz3;
import wq4.wy3;
import x52.nl;

/* loaded from: classes3.dex */
public final class x0 extends e {
    public final LiveMutableData A;
    public com.tencent.mm.protobuf.g B;
    public String C;
    public final kotlinx.coroutines.flow.i2 D;
    public final kotlinx.coroutines.flow.i2 E;
    public LinkedList F;
    public long G;

    /* renamed from: f */
    public final String f444309f;

    /* renamed from: g */
    public jx3 f444310g;

    /* renamed from: h */
    public long f444311h;

    /* renamed from: i */
    public Integer f444312i;

    /* renamed from: m */
    public long f444313m;

    /* renamed from: n */
    public byte[] f444314n;

    /* renamed from: o */
    public final LiveMutableData f444315o;

    /* renamed from: p */
    public tz3 f444316p;

    /* renamed from: q */
    public jp1 f444317q;

    /* renamed from: r */
    public hu1 f444318r;

    /* renamed from: s */
    public vh0.i f444319s;

    /* renamed from: t */
    public FinderObjectDesc f444320t;

    /* renamed from: u */
    public String f444321u;

    /* renamed from: v */
    public String f444322v;

    /* renamed from: w */
    public String f444323w;

    /* renamed from: x */
    public String f444324x;

    /* renamed from: y */
    public vz3 f444325y;

    /* renamed from: z */
    public boolean f444326z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444309f = "LiveCoreSlice@" + hashCode();
        this.f444315o = new LiveMutableData();
        this.f444316p = new tz3();
        jp1 jp1Var = new jp1();
        jp1Var.set(2, 1);
        this.f444317q = jp1Var;
        this.f444321u = "";
        this.f444322v = "";
        this.f444323w = "";
        this.f444324x = "";
        this.A = new LiveMutableData();
        this.C = "";
        this.D = kotlinx.coroutines.flow.h3.a(o60.CREATELIVEPAGEMODE_DEFAULT_MODE);
        this.E = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x015b A[EDGE_INSN: B:262:0x015b->B:195:0x015b BREAK  A[LOOP:0: B:176:0x011f->B:266:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[LOOP:0: B:176:0x011f->B:266:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A3() {
        /*
            Method dump skipped, instructions count: 761
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.x0.A3():void");
    }

    public final kotlinx.coroutines.flow.i2 B3() {
        return this.D;
    }

    public final byte[] C3() {
        return this.f444314n;
    }

    public final jp1 D3() {
        return this.f444317q;
    }

    public final int E3() {
        hu1 hu1Var = this.f444318r;
        if (hu1Var != null) {
            return hu1Var.getInteger(0);
        }
        return 0;
    }

    public final hu1 F3() {
        return this.f444318r;
    }

    public final tz3 G3() {
        return this.f444316p;
    }

    public final int I3() {
        hu1 hu1Var = this.f444318r;
        if (hu1Var != null) {
            return hu1Var.getInteger(1);
        }
        return 0;
    }

    public final String J3() {
        return this.f444321u;
    }

    public final long K3() {
        return this.f444313m;
    }

    public final String L3() {
        return "objectId:" + ah0.v.t(this.f444313m) + " nicknameOption:" + this.f444323w + " liveInfo:" + this.f444317q.getLong(0) + ' ' + this.f444317q.getLong(19);
    }

    public final boolean M3() {
        return ((v0) business(v0.class)).P4;
    }

    public final boolean N3() {
        if (!S3()) {
            return false;
        }
        hu1 hu1Var = this.f444318r;
        return hu1Var != null && hu1Var.getInteger(1) == 8;
    }

    public final boolean O3() {
        if (!S3()) {
            return false;
        }
        hu1 hu1Var = this.f444318r;
        return hu1Var != null && hu1Var.getInteger(1) == 2;
    }

    public final boolean P3() {
        hu1 hu1Var = this.f444318r;
        return hu1Var != null && hu1Var.getInteger(0) == 1;
    }

    public final boolean Q3() {
        return S3();
    }

    public final boolean R3() {
        return this.f444317q.getInteger(12) == 1 && this.f444317q.getInteger(76) == 6;
    }

    public final boolean S3() {
        hu1 hu1Var = this.f444318r;
        return hu1Var != null && hu1Var.getInteger(0) == 2;
    }

    public final void T3(tz3 respLiveSdkInfo, jp1 jp1Var, com.tencent.mm.protobuf.g gVar) {
        String string;
        jp1 jp1Var2;
        kotlin.jvm.internal.o.g(respLiveSdkInfo, "respLiveSdkInfo");
        uz3 uz3Var = new uz3();
        byte[] bArr = respLiveSdkInfo.f411177m.f181696a;
        if (bArr == null) {
            uz3Var = null;
        } else {
            try {
                uz3Var.parseFrom(bArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        x0 x0Var = (x0) business(x0.class);
        vz3 vz3Var = uz3Var != null ? uz3Var.f412114d : null;
        if (vz3Var != null) {
            x0Var.b4(vz3Var);
        }
        ((x0) business(x0.class)).f444316p = respLiveSdkInfo;
        ((x0) business(x0.class)).X3(jp1Var == null ? new jp1() : jp1Var);
        String str = this.f444309f;
        if (jp1Var != null) {
            jx3 jx3Var = ((x0) business(x0.class)).f444310g;
            if (jx3Var != null) {
                jx3Var.set(1, jp1Var);
            }
            StringBuilder sb6 = new StringBuilder("checkattachParams processJoinLiveResponse ");
            jx3 jx3Var2 = ((x0) business(x0.class)).f444310g;
            sb6.append((jx3Var2 == null || (jp1Var2 = (jp1) jx3Var2.getCustom(1)) == null) ? null : Integer.valueOf(jp1Var2.hashCode()));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
        x0 x0Var2 = (x0) business(x0.class);
        if (((x0) business(x0.class)).f444317q.getLong(0) == 0) {
            string = "";
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(((x0) business(x0.class)).f444317q.getLong(0));
            sb7.append('_');
            sb7.append(System.currentTimeMillis());
            string = sb7.toString();
        }
        x0Var2.d4(string);
        if (((x0) business(x0.class)).f444317q.getInteger(4) <= 0) {
            ((x0) business(x0.class)).f444317q.set(4, Integer.valueOf(kc.e()));
        }
        ((x0) business(x0.class)).W3(gVar != null ? gVar.f181696a : null);
        if (md2.j4.f304079a.E()) {
            StringBuilder sb8 = new StringBuilder("join live liveCookies ");
            byte[] bytes = ((x0) business(x0.class)).f444314n;
            if (bytes == null) {
                bytes = "".getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            }
            sb8.append(Base64.encodeToString(bytes, 2));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb8.toString(), null);
        }
    }

    public final void U3(long j16) {
        this.G = j16;
    }

    public final void V3(FinderObjectDesc finderObjectDesc) {
        this.f444320t = finderObjectDesc;
    }

    public final void W3(byte[] bArr) {
        Boolean boolValueOf;
        this.f444314n = bArr;
        com.tencent.mm.sdk.platformtools.m2.j(this.f444309f, "liveCookies has change", null);
        StringBuilder sb6 = new StringBuilder("cookie is Empty: ");
        if (bArr != null) {
            boolValueOf = Boolean.valueOf(bArr.length == 0);
        } else {
            boolValueOf = null;
        }
        sb6.append(boolValueOf);
        sb6.append(", ");
        sb6.append(bArr != null ? bArr.hashCode() : 0);
        sb6.append(" , ");
        sb6.append(this);
        com.tencent.mm.sdk.platformtools.m2.j("ken_debug", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.o("ken_debug", "", new Object[0]);
    }

    public final void X3(jp1 value) {
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(value, "value");
        this.f444317q = value;
        StringBuilder sb6 = new StringBuilder("#liveInfo set (");
        sb6.append(value.hashCode());
        sb6.append(")liveId:");
        sb6.append(value.getLong(0));
        sb6.append(", liveStatus:");
        sb6.append(value.getInteger(2));
        sb6.append(" live_flag=");
        sb6.append(value.getInteger(37));
        sb6.append(" purchase_info.charge_flag=");
        ay1 ay1Var = (ay1) value.getCustom(28);
        sb6.append(ay1Var != null ? Integer.valueOf(ay1Var.getInteger(0)) : null);
        sb6.append(" purchase_info.payment_buff.size=");
        ay1 ay1Var2 = (ay1) value.getCustom(28);
        sb6.append((ay1Var2 == null || (byteString = ay1Var2.getByteString(6)) == null) ? null : Integer.valueOf(byteString.f181696a.length));
        sb6.append(" biz_info.username=");
        or0 or0Var = (or0) value.getCustom(40);
        sb6.append(or0Var != null ? or0Var.getString(1) : null);
        sb6.append(" newOnlineInfo=");
        wy3 wy3Var = (wy3) value.getCustom(74);
        sb6.append(wy3Var != null ? wy3Var.toJSON() : null);
        sb6.append(" liveInfo=");
        sb6.append(qd2.a.f335566a.y(value));
        com.tencent.mm.sdk.platformtools.m2.j(this.f444309f, sb6.toString(), null);
        this.f444315o.postValue(Integer.valueOf(value.getInteger(37)));
        if (ah0.v.y(value.getInteger(37), 64)) {
            d dVar = (d) business(d.class);
            or0 or0Var2 = (or0) value.getCustom(40);
            String string = or0Var2 != null ? or0Var2.getString(1) : null;
            or0 or0Var3 = (or0) value.getCustom(40);
            String string2 = or0Var3 != null ? or0Var3.getString(0) : null;
            or0 or0Var4 = (or0) value.getCustom(40);
            dVar.C3(string, string2, or0Var4 != null ? or0Var4.getInteger(2) : 0);
        }
        g0 g0Var = (g0) business(g0.class);
        ay1 ay1Var3 = (ay1) value.getCustom(28);
        g0Var.f443781g = ay1Var3 != null ? ay1Var3.getByteString(6) : null;
        ((g0) business(g0.class)).J3("liveCoreSlice", (u52) value.getCustom(27));
        MMCrashReportContents.E.e(Long.valueOf(value.getLong(0)));
        MMBugReportContents.f50582k.f50790s.e(Long.valueOf(value.getLong(0)));
    }

    public final void Y3(hu1 hu1Var) {
        this.f444318r = hu1Var;
        aq2.b bVar = aq2.b.f8722a;
        StringBuilder sb6 = new StringBuilder("set liveModeInfo ");
        hu1 hu1Var2 = this.f444318r;
        sb6.append(hu1Var2 != null ? ah0.b0.g(hu1Var2) : null);
        bVar.d(this.f444309f, sb6.toString());
    }

    public final void a4(vh0.i iVar) {
        this.f444319s = iVar;
        aq2.b.f8722a.d(this.f444309f, "set liveRoomModel " + iVar);
    }

    public final void b4(vz3 vz3Var) {
        StringBuilder sb6 = new StringBuilder("------videoParams------\n");
        if (vz3Var != null) {
            sb6.append("defaultVideoParams = :[encResEnum:" + vz3Var.f412982d + ", capFps:" + vz3Var.f412984f + ", encBR:" + vz3Var.f412985g + ", encBR_Min:" + vz3Var.f412992q + "]\n");
            StringBuilder sb7 = new StringBuilder("mic_big_9_16 = :[encResEnum:");
            fm6 fm6Var = vz3Var.B;
            sb7.append(fm6Var != null ? Integer.valueOf(fm6Var.f399192d) : null);
            sb7.append(", capFps:");
            fm6 fm6Var2 = vz3Var.B;
            sb7.append(fm6Var2 != null ? Integer.valueOf(fm6Var2.f399193e) : null);
            sb7.append(", encBR:");
            fm6 fm6Var3 = vz3Var.B;
            sb7.append(fm6Var3 != null ? Integer.valueOf(fm6Var3.f399194f) : null);
            sb7.append(", encBR_Min:");
            fm6 fm6Var4 = vz3Var.B;
            sb7.append(fm6Var4 != null ? Integer.valueOf(fm6Var4.f399195g) : null);
            sb7.append("]\n");
            sb6.append(sb7.toString());
            StringBuilder sb8 = new StringBuilder("mic_middle_9_16 = :[encResEnum:");
            fm6 fm6Var5 = vz3Var.C;
            sb8.append(fm6Var5 != null ? Integer.valueOf(fm6Var5.f399192d) : null);
            sb8.append(", capFps:");
            fm6 fm6Var6 = vz3Var.C;
            sb8.append(fm6Var6 != null ? Integer.valueOf(fm6Var6.f399193e) : null);
            sb8.append(", encBR:");
            fm6 fm6Var7 = vz3Var.C;
            sb8.append(fm6Var7 != null ? Integer.valueOf(fm6Var7.f399194f) : null);
            sb8.append(", encBR_Min:");
            fm6 fm6Var8 = vz3Var.C;
            sb8.append(fm6Var8 != null ? Integer.valueOf(fm6Var8.f399195g) : null);
            sb8.append("]\n");
            sb6.append(sb8.toString());
            StringBuilder sb9 = new StringBuilder("mic_small_9_16 = :[encResEnum:");
            fm6 fm6Var9 = vz3Var.D;
            sb9.append(fm6Var9 != null ? Integer.valueOf(fm6Var9.f399192d) : null);
            sb9.append(", capFps:");
            fm6 fm6Var10 = vz3Var.D;
            sb9.append(fm6Var10 != null ? Integer.valueOf(fm6Var10.f399193e) : null);
            sb9.append(", encBR:");
            fm6 fm6Var11 = vz3Var.D;
            sb9.append(fm6Var11 != null ? Integer.valueOf(fm6Var11.f399194f) : null);
            sb9.append(", encBR_Min:");
            fm6 fm6Var12 = vz3Var.D;
            sb9.append(fm6Var12 != null ? Integer.valueOf(fm6Var12.f399195g) : null);
            sb9.append("]\n");
            sb6.append(sb9.toString());
            StringBuilder sb10 = new StringBuilder("mic_middle_1_1 = :[encResEnum:");
            fm6 fm6Var13 = vz3Var.E;
            sb10.append(fm6Var13 != null ? Integer.valueOf(fm6Var13.f399192d) : null);
            sb10.append(", capFps:");
            fm6 fm6Var14 = vz3Var.E;
            sb10.append(fm6Var14 != null ? Integer.valueOf(fm6Var14.f399193e) : null);
            sb10.append(", encBR:");
            fm6 fm6Var15 = vz3Var.E;
            sb10.append(fm6Var15 != null ? Integer.valueOf(fm6Var15.f399194f) : null);
            sb10.append(", encBR_Min:");
            fm6 fm6Var16 = vz3Var.E;
            sb10.append(fm6Var16 != null ? Integer.valueOf(fm6Var16.f399195g) : null);
            sb10.append("]\n");
            sb6.append(sb10.toString());
            StringBuilder sb11 = new StringBuilder("mic_small_1_1 = :[encResEnum:");
            fm6 fm6Var17 = vz3Var.F;
            sb11.append(fm6Var17 != null ? Integer.valueOf(fm6Var17.f399192d) : null);
            sb11.append(", capFps:");
            fm6 fm6Var18 = vz3Var.F;
            sb11.append(fm6Var18 != null ? Integer.valueOf(fm6Var18.f399193e) : null);
            sb11.append(", encBR:");
            fm6 fm6Var19 = vz3Var.F;
            sb11.append(fm6Var19 != null ? Integer.valueOf(fm6Var19.f399194f) : null);
            sb11.append(", encBR_Min:");
            fm6 fm6Var20 = vz3Var.F;
            sb11.append(fm6Var20 != null ? Integer.valueOf(fm6Var20.f399195g) : null);
            sb11.append("]\n");
            sb6.append(sb11.toString());
        }
        sb6.append("------videoParams------");
        com.tencent.mm.sdk.platformtools.m2.j(this.f444309f, sb6.toString(), null);
        this.f444325y = vz3Var;
    }

    public final void c4(long j16) {
        this.f444313m = j16;
        if (j16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.o(this.f444309f, "may be invalid", new Object[0]);
        }
    }

    public final void d4(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j(this.f444309f, "write uniqueId to:".concat(value), null);
        this.f444324x = value;
    }

    public final void e4() {
        if ((!wk5.n0.K(this.C)) && f4()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f444309f, "newOnlineInfo: online member panel is open. Force online count str to " + this.C, null);
            wy3 wy3Var = (wy3) this.f444317q.getCustom(74);
            if (wy3Var == null) {
                return;
            }
            wy3Var.set(0, this.C);
        }
    }

    public final boolean f4() {
        nl nlVar = nl.f420402a;
        oh5.g gVar = nl.f420581w2;
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == -1) {
            wy3 wy3Var = (wy3) this.f444317q.getCustom(74);
            if (wy3Var != null && wy3Var.getBoolean(2)) {
                return true;
            }
        } else if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        com.tencent.mm.sdk.platformtools.m2.j(this.f444309f, "coreSlice Clear", null);
        this.f444311h = 0L;
        c4(0L);
        X3(new jp1());
        this.f444316p = new tz3();
        W3(null);
        a4(null);
        this.f444320t = null;
        this.f444321u = "";
        this.f444323w = "";
        d4("");
        b4(null);
        this.f444326z = false;
    }
}
