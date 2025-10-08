package yx4;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.o3;
import dz0.ua;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rd5.t0;
import vj.a8;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f440300a;

    /* renamed from: b, reason: collision with root package name */
    public final String f440301b;

    /* renamed from: c, reason: collision with root package name */
    public final int f440302c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f440303d;

    /* renamed from: e, reason: collision with root package name */
    public View f440304e;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f440305f;

    /* renamed from: g, reason: collision with root package name */
    public u f440306g;

    /* renamed from: h, reason: collision with root package name */
    public int f440307h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f440308i;

    /* renamed from: j, reason: collision with root package name */
    public final x0 f440309j;

    /* renamed from: k, reason: collision with root package name */
    public q2 f440310k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f440311l;

    public o(Context activity, String chatRoomId, int i16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        this.f440300a = activity;
        this.f440301b = chatRoomId;
        this.f440302c = i16;
        x0 x0VarB = y0.b();
        this.f440309j = x0VarB;
        this.f440303d = ((ua) ((a8) n0.c(a8.class))).sa();
        m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "initView >> " + hashCode(), null);
        ((ua) ((a8) n0.c(a8.class))).getClass();
        m2.j("MicroMsg.ImageQueryTecReporter", "restTecReporter", null);
        fs4.l.f233262w = String.valueOf(System.currentTimeMillis());
        fs4.l.f233241b = 0L;
        fs4.l.f233242c = "";
        fs4.l.f233243d = "";
        fs4.l.f233244e = 0L;
        fs4.l.f233245f = 0L;
        fs4.l.f233246g = 0L;
        fs4.l.f233247h = 0L;
        fs4.l.f233248i = 0L;
        fs4.l.f233249j = 0L;
        fs4.l.f233250k = 0L;
        fs4.l.f233251l = "";
        fs4.l.f233252m = 0L;
        fs4.l.f233253n = 0L;
        fs4.l.f233254o = "";
        fs4.l.f233255p = "";
        fs4.l.f233256q = 0L;
        fs4.l.f233257r = "";
        fs4.l.f233258s = 0L;
        fs4.l.f233259t = 0L;
        fs4.l.f233260u = 0L;
        fs4.l.f233261v = 0L;
        fs4.l.f233263x = "";
        m2.j("MicroMsg.ImageQueryReporter", "resetReporter", null);
        fs4.k.f233221c = "";
        fs4.k.f233220b = "";
        fs4.k.f233222d = 0;
        fs4.k.f233224f = "";
        fs4.k.f233225g = "";
        fs4.k.f233226h = 0;
        fs4.k.f233227i = 0;
        fs4.k.f233228j = "";
        fs4.k.f233229k = 0;
        fs4.k.f233230l = 0;
        fs4.k.f233231m = 0;
        fs4.k.f233232n = 0L;
        fs4.k.f233233o = 2;
        fs4.k.f233237s = 0L;
        fs4.k.f233238t = false;
        fs4.k.f233239u = false;
        fs4.k.f233234p = 0;
        fs4.k.f233235q = 0;
        fs4.k.f233236r = 0;
        m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "reset", null);
        fs4.i.f233207b = 0L;
        fs4.i.f233208c = 0L;
        fs4.i.f233209d = 0L;
        fs4.i.f233210e = 0L;
        fs4.i.f233211f = 0L;
        fs4.i.f233212g = 0L;
        fs4.i.f233213h = 0L;
        fs4.i.f233214i = 0L;
        fs4.i.f233216k = 0L;
        fs4.i.f233215j = 0L;
        fs4.i.f233217l = false;
        fs4.k.f233221c = String.valueOf(System.currentTimeMillis());
        ((ua) ((a8) n0.c(a8.class))).ga(9);
        MMActivity mMActivity = (MMActivity) activity;
        View viewFindViewById = mMActivity.findViewById(R.id.me7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f440304e = mMActivity.findViewById(R.id.hii);
        this.f440305f = (RecyclerView) mMActivity.findViewById(R.id.hik);
        if (!((ua) ((a8) n0.c(a8.class))).ma()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            c("");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = this.f440305f;
        kotlin.jvm.internal.o.d(recyclerView);
        this.f440306g = new u(recyclerView, activity);
        this.f440307h = is4.a.c(activity, nk.c(activity));
        m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "navigationBarHeight: " + this.f440307h, null);
        if (this.f440303d) {
            if (!a()) {
                ((ua) ((a8) n0.c(a8.class))).aa(chatRoomId);
            }
            u uVar = this.f440306g;
            if (uVar != null) {
                uVar.a(new c(this), new d(this));
            }
            if (!a()) {
                yo.n nVar = yo.o.f438025c;
                boolean z16 = nVar != null ? nVar.f438013e : false;
                m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "getManagerIsDoingWork >> " + z16, null);
                if (!z16) {
                    this.f440311l = true;
                    this.f440310k = kotlinx.coroutines.l.d(x0VarB, p1.f293216c, null, new e(this, null), 2, null);
                }
            }
        } else {
            RecyclerView recyclerView2 = this.f440305f;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
            c("");
        }
        View view = this.f440304e;
        if (view != null) {
            view.setOnClickListener(new f(this));
        }
    }

    public final boolean a() {
        int i16 = this.f440302c;
        return i16 == 3 || i16 == 4;
    }

    public final void b() {
        m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "onFinish" + hashCode(), null);
        if (a()) {
            Intent intent = new Intent();
            intent.putExtra("RESULT_OPEN_FEATURE", this.f440308i);
            Context context = this.f440300a;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).setResult(-1, intent);
        }
    }

    public final void c(String exposeQuery) {
        kotlin.jvm.internal.o.g(exposeQuery, "exposeQuery");
        ((t0) t0.f344539d).p(new h(this, exposeQuery));
    }

    public final void d() {
        View viewInflate = ad.b(this.f440300a).inflate(R.layout.bmc, (ViewGroup) null);
        o3 o3Var = new o3(this.f440300a, 0, 0, false, true);
        o3Var.j(viewInflate);
        o3Var.A();
        ((ua) ((a8) n0.c(a8.class))).fa(101);
        ((Button) viewInflate.findViewById(R.id.czi)).setOnClickListener(new j(o3Var));
        ((Button) viewInflate.findViewById(R.id.czr)).setOnClickListener(new l(this, o3Var));
        ((TextView) viewInflate.findViewById(R.id.f40701cz2)).setOnClickListener(new m(this));
        ((TextView) viewInflate.findViewById(R.id.f40702cz3)).setOnClickListener(new n(this, o3Var));
    }
}
