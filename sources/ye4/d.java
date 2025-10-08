package ye4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.o3;
import iw1.d0;
import iw1.e0;
import tw4.g4;
import tw4.o4;
import tw4.t4;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: a */
    public final o3 f435240a;

    /* renamed from: b */
    public final Context f435241b;

    /* renamed from: c */
    public o4 f435242c;

    /* renamed from: d */
    public t4 f435243d;

    /* renamed from: e */
    public t4 f435244e;

    /* renamed from: f */
    public g4 f435245f;

    /* renamed from: g */
    public g4 f435246g;

    /* renamed from: h */
    public c f435247h;

    /* renamed from: i */
    public RecyclerView f435248i;

    /* renamed from: j */
    public View f435249j;

    /* renamed from: k */
    public boolean f435250k = false;

    /* renamed from: l */
    public boolean f435251l = false;

    /* renamed from: m */
    public int f435252m = 0;

    public d(Context context) {
        a aVar = new a(this);
        this.f435241b = context;
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_payment_select_remove_confirm_button_android, false)) {
            this.f435240a = new o3(context, 0, 3);
        } else {
            this.f435240a = new o3(context, 2, 3);
        }
        this.f435245f = new g4(context);
        this.f435246g = new g4(context);
        this.f435248i = new RecyclerView(context, null);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.f435248i.setFocusable(false);
        this.f435248i.setLayoutParams(layoutParams);
        this.f435248i.setHasFixedSize(true);
        this.f435248i.setLayoutManager(new LinearLayoutManager(context));
        this.f435248i.setItemViewCacheSize(20);
        this.f435248i.setPadding(0, 0, 0, 0);
        c cVar = new c(this);
        this.f435247h = cVar;
        cVar.f435238e = this.f435245f;
        cVar.f435237d = aVar;
        this.f435248i.setAdapter(cVar);
        o3 o3Var = this.f435240a;
        if (o3Var != null) {
            o3Var.j(this.f435248i);
        }
    }

    public boolean a() {
        return this.f435240a.h();
    }

    public void b() {
        c cVar = this.f435247h;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
        this.f435240a.A();
    }

    public void c() {
        this.f435240a.z();
    }

    public void d() {
        c cVar;
        o4 o4Var = this.f435242c;
        if (o4Var != null) {
            o4Var.onCreateMMMenu(this.f435245f);
        }
        this.f435248i.setPadding(0, 0, 0, 0);
        if (this.f435246g != null && (cVar = this.f435247h) != null) {
            cVar.notifyDataSetChanged();
        }
        this.f435240a.A();
    }
}
