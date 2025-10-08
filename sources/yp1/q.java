package yp1;

import android.view.View;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import vp1.z;

/* loaded from: classes13.dex */
public class q implements rp1.a, up1.b {

    /* renamed from: a, reason: collision with root package name */
    public final z f438328a;

    /* renamed from: b, reason: collision with root package name */
    public final View f438329b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageButton f438330c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f438331d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f438332e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f438333f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f438334g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f438335h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f438336i = false;

    /* renamed from: j, reason: collision with root package name */
    public String f438337j = "";

    /* renamed from: k, reason: collision with root package name */
    public boolean f438338k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f438339l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f438340m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f438341n = false;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f438342o;

    public q(z zVar, View view, up1.a aVar, long j16) {
        this.f438328a = zVar;
        this.f438329b = view;
        zVar.f385363c = this;
        WeImageButton weImageButton = (WeImageButton) view.findViewById(R.id.d8a);
        WeImageButton weImageButton2 = (WeImageButton) view.findViewById(R.id.d88);
        WeImageButton weImageButton3 = (WeImageButton) view.findViewById(R.id.d89);
        WeImageButton weImageButton4 = (WeImageButton) view.findViewById(R.id.d87);
        WeImageButton weImageButton5 = (WeImageButton) view.findViewById(R.id.d86);
        WeImageButton weImageButton6 = (WeImageButton) view.findViewById(R.id.d8_);
        this.f438330c = weImageButton6;
        weImageButton.setVisibility((j16 & 1) == 0 ? 8 : 0);
        weImageButton2.setVisibility((j16 & 16) == 0 ? 8 : 0);
        weImageButton3.setVisibility((j16 & 4096) == 0 ? 8 : 0);
        weImageButton4.setVisibility((j16 & 65536) == 0 ? 8 : 0);
        weImageButton5.setVisibility((j16 & 256) == 0 ? 8 : 0);
        weImageButton6.setVisibility((j16 & 1048576) == 0 ? 8 : 0);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.d8z);
        this.f438331d = linearLayout;
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.pog);
        this.f438332e = linearLayout2;
        LinearLayout linearLayout3 = (LinearLayout) linearLayout.findViewById(R.id.poe);
        this.f438333f = linearLayout3;
        LinearLayout linearLayout4 = (LinearLayout) linearLayout.findViewById(R.id.pof);
        LinearLayout linearLayout5 = (LinearLayout) linearLayout.findViewById(R.id.jqt);
        this.f438334g = linearLayout5;
        LinearLayout linearLayout6 = (LinearLayout) linearLayout.findViewById(R.id.po_);
        this.f438335h = linearLayout6;
        linearLayout2.setVisibility((j16 & 16777216) == 0 ? 8 : 0);
        linearLayout3.setVisibility((j16 & 268435456) == 0 ? 8 : 0);
        linearLayout4.setVisibility((j16 & 4294967296L) == 0 ? 8 : 0);
        linearLayout5.setVisibility((j16 & 68719476736L) == 0 ? 8 : 0);
        linearLayout6.setVisibility((j16 & 1099511627776L) == 0 ? 8 : 0);
        weImageButton.setOnClickListener(new h(this, aVar));
        weImageButton2.setOnClickListener(new i(this, aVar));
        this.f438342o = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_jump_to_record_media, true);
        weImageButton5.setOnClickListener(new j(this, aVar));
        weImageButton6.setOnClickListener(new k(this, aVar, zVar));
        linearLayout2.setOnClickListener(new l(this, aVar));
        linearLayout3.setOnClickListener(new m(this, aVar));
        linearLayout4.setOnClickListener(new n(this, zVar, aVar));
        linearLayout5.setOnClickListener(new o(this, aVar));
        linearLayout6.setOnClickListener(new p(this, aVar));
        weImageButton3.setOnClickListener(new a(this, aVar));
        weImageButton4.setOnClickListener(new c(this, aVar));
    }

    public static void a(q qVar, View view, boolean z16) {
        qVar.getClass();
        view.postDelayed(new g(qVar, view, z16), 100L);
    }

    public static void b(q qVar, up1.a aVar) {
        qVar.getClass();
        ((EditorUI) aVar).c7(true, 50L);
        qVar.c(1, 0L);
    }

    public void c(int i16, long j16) {
        this.f438329b.postDelayed(new d(this, i16), j16);
    }

    public void d(up1.a aVar) {
        int i16;
        this.f438330c.setImageResource(R.drawable.f38197sa);
        if (this.f438336i) {
            this.f438336i = false;
            pp1.g gVarA = pp1.g.a();
            if (gVarA.f329380a && !gVarA.f329383d) {
                gVarA.b();
            }
            pp1.g gVarA2 = pp1.g.a();
            String str = w6.k(gVarA2.f329390k) ? gVarA2.f329390k : "";
            int i17 = (int) pp1.g.a().f329382c;
            int iJ = (int) t1.j(i17);
            vp1.d dVarQ = vp1.d.q();
            synchronized (dVarQ) {
                if (dVarQ.f385312a != null) {
                    i16 = 0;
                    while (i16 < dVarQ.f385312a.size()) {
                        if (((qp1.a) dVarQ.f385312a.get(i16)).b() == 4 && ((qp1.n) dVarQ.f385312a.get(i16)).f338735w.booleanValue()) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    i16 = -1;
                } else {
                    i16 = -1;
                }
            }
            qp1.a aVarL = vp1.d.q().l(i16);
            if (!w6.k(str)) {
                m2.e("MicroMsg.EditorFooterPanel", "voicePath not exist, remove data from data list and ui.", null);
                vp1.d.q().w(i16, false);
                if (aVar != null) {
                    aVar.y1(i16);
                }
                qp1.l lVar = new qp1.l();
                lVar.f338724s = "";
                lVar.f338698b = true;
                lVar.f338703g = false;
                vp1.d.q().a(i16, lVar, true);
                vp1.d.q().d(i16 - 1, i16 + 1, true);
                return;
            }
            if (i16 == -1 || aVarL == null || aVarL.b() != 4) {
                return;
            }
            qp1.n nVar = (qp1.n) aVarL;
            nVar.f338735w = Boolean.FALSE;
            nVar.f338713p = 4;
            nVar.f338714q = true;
            ((String) t1.m(a3.f181960a, iJ)).getClass();
            nVar.f338715r = str;
            nVar.f338731v = i17;
            up1.a aVar2 = vp1.d.q().f385313b;
            if (aVar2 != null) {
                aVar2.f3(i16, 0L);
            }
        }
    }
}
