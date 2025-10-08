package yj1;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerFrameLayout;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.pigeon.biz.BizInteractiveUserInfo;

/* loaded from: classes9.dex */
public final class z0 extends RelativeLayout {
    public static final /* synthetic */ int K = 0;
    public final WeImageView A;
    public final LinearLayout B;
    public final TextView C;
    public final TextView D;
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final View H;
    public final LinearLayout I;

    /* renamed from: J, reason: collision with root package name */
    public xj1.a f437268J;

    /* renamed from: d, reason: collision with root package name */
    public final o3 f437269d;

    /* renamed from: e, reason: collision with root package name */
    public final View f437270e;

    /* renamed from: f, reason: collision with root package name */
    public final RelativeLayout f437271f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f437272g;

    /* renamed from: h, reason: collision with root package name */
    public final RoundCornerFrameLayout f437273h;

    /* renamed from: i, reason: collision with root package name */
    public final RoundCornerImageView f437274i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f437275m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f437276n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f437277o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f437278p;

    /* renamed from: q, reason: collision with root package name */
    public final LinearLayout f437279q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f437280r;

    /* renamed from: s, reason: collision with root package name */
    public final LinearLayout f437281s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f437282t;

    /* renamed from: u, reason: collision with root package name */
    public final LinearLayout f437283u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f437284v;

    /* renamed from: w, reason: collision with root package name */
    public final WeImageView f437285w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f437286x;

    /* renamed from: y, reason: collision with root package name */
    public final WeImageView f437287y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f437288z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context, o3 sheet) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        this.f437269d = sheet;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dyj, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f437270e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.cgi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f437271f = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tae);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f437272g = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.bys);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f437273h = (RoundCornerFrameLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.taf);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f437274i = (RoundCornerImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.u2b);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f437275m = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.u2a);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f437276n = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.u2_);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f437277o = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.u29);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f437278p = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.f42489tk2);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f437279q = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.u2d);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f437280r = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.t87);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f437281s = (LinearLayout) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.u2c);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f437282t = (TextView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.t_m);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f437283u = (LinearLayout) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.t_p);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f437284v = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R.id.t_q);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f437285w = (WeImageView) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.t_r);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.f437286x = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R.id.t_s);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.f437287y = (WeImageView) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R.id.t_v);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.f437288z = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R.id.t_w);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.A = (WeImageView) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R.id.f39997se2);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.B = (LinearLayout) viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(R.id.t_n);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.C = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R.id.t_o);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.D = (TextView) viewFindViewById22;
        View viewFindViewById23 = viewInflate.findViewById(R.id.kqj);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        this.E = (LinearLayout) viewFindViewById23;
        View viewFindViewById24 = viewInflate.findViewById(R.id.t_t);
        kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
        this.F = (TextView) viewFindViewById24;
        View viewFindViewById25 = viewInflate.findViewById(R.id.t_u);
        kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
        this.G = (TextView) viewFindViewById25;
        View viewFindViewById26 = viewInflate.findViewById(R.id.soi);
        kotlin.jvm.internal.o.f(viewFindViewById26, "findViewById(...)");
        this.H = viewFindViewById26;
        View viewFindViewById27 = viewInflate.findViewById(R.id.t_x);
        kotlin.jvm.internal.o.f(viewFindViewById27, "findViewById(...)");
        this.I = (LinearLayout) viewFindViewById27;
    }

    public static final void a(z0 z0Var, BizInteractiveUserInfo bizInteractiveUserInfo) {
        z0Var.getClass();
        uj1.k kVar = uj1.k.f373408a;
        String identityName = bizInteractiveUserInfo.getIdentityName();
        kotlin.jvm.internal.o.d(identityName);
        xj1.a aVarA = kVar.a(zj1.l.a(identityName));
        if (aVarA != null) {
            z0Var.d(aVarA);
            return;
        }
        xj1.a aVar = new xj1.a();
        aVar.field_nickname = bizInteractiveUserInfo.getNickname();
        aVar.field_headImgUrl = bizInteractiveUserInfo.getHeadImgUrl();
        String identityName2 = bizInteractiveUserInfo.getIdentityName();
        kotlin.jvm.internal.o.d(identityName2);
        aVar.field_openid = zj1.l.a(identityName2);
        Long identityType = bizInteractiveUserInfo.getIdentityType();
        aVar.field_identityType = identityType != null ? (int) identityType.longValue() : 0;
        z0Var.d(aVar);
        rj1.z0.da().G0(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0e3f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0fd7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x1054  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x1148  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 4668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yj1.z0.b():void");
    }

    public final String c() {
        Resources resources;
        int i16;
        xj1.a aVar = this.f437268J;
        kotlin.jvm.internal.o.d(aVar);
        String str = aVar.field_country;
        String string = "";
        if (!(str == null || str.length() == 0)) {
            StringBuilder sb6 = new StringBuilder("");
            xj1.a aVar2 = this.f437268J;
            kotlin.jvm.internal.o.d(aVar2);
            sb6.append(aVar2.field_country);
            sb6.append(' ');
            string = sb6.toString();
        }
        xj1.a aVar3 = this.f437268J;
        kotlin.jvm.internal.o.d(aVar3);
        String str2 = aVar3.field_province;
        if (!(str2 == null || str2.length() == 0)) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            xj1.a aVar4 = this.f437268J;
            kotlin.jvm.internal.o.d(aVar4);
            sb7.append(aVar4.field_province);
            sb7.append(' ');
            string = sb7.toString();
        }
        xj1.a aVar5 = this.f437268J;
        kotlin.jvm.internal.o.d(aVar5);
        String str3 = aVar5.field_city;
        if (!(str3 == null || str3.length() == 0)) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(string);
            xj1.a aVar6 = this.f437268J;
            kotlin.jvm.internal.o.d(aVar6);
            sb8.append(aVar6.field_city);
            sb8.append(' ');
            string = sb8.toString();
        }
        xj1.a aVar7 = this.f437268J;
        kotlin.jvm.internal.o.d(aVar7);
        if (aVar7.field_sex == 0) {
            return string;
        }
        StringBuilder sb9 = new StringBuilder();
        sb9.append(string);
        xj1.a aVar8 = this.f437268J;
        kotlin.jvm.internal.o.d(aVar8);
        if (aVar8.field_sex == 1) {
            resources = getResources();
            i16 = R.string.j1n;
        } else {
            resources = getResources();
            i16 = R.string.j1m;
        }
        sb9.append(resources.getString(i16));
        return sb9.toString();
    }

    public final void d(xj1.a aVar) {
        this.f437268J = aVar;
        ah0.v.V(new y0(this));
    }
}
