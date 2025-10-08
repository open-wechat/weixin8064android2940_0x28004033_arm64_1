package zo2;

import aj0.c;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.i;
import e72.l;
import e72.m;
import e72.o;
import md2.k4;
import org.json.JSONException;
import rg0.j1;
import xc2.e;
import zd2.v0;
import zk2.r6;

/* loaded from: classes3.dex */
public final class b extends r6 implements o, l, m {

    /* renamed from: d */
    public final ViewGroup f446509d;

    /* renamed from: e */
    public final c f446510e;

    /* renamed from: f */
    public final i f446511f;

    /* renamed from: g */
    public final String f446512g;

    /* renamed from: h */
    public boolean f446513h;

    /* renamed from: i */
    public final View f446514i;

    /* renamed from: m */
    public final String f446515m;

    public b(ViewGroup root, c statusMonitor, i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f446509d = root;
        this.f446510e = statusMonitor;
        this.f446511f = basePlugin;
        this.f446512g = "portrait_action_goto_create_lottery";
        this.f446513h = true;
        View viewFindViewById = root.findViewById(R.id.p_3);
        this.f446514i = viewFindViewById;
        TextView textView = (TextView) root.findViewById(R.id.p8x);
        this.f446515m = "anchorlive.bottom.tools.vote";
        root.setOnClickListener(new a(this));
        e eVar = e.f422337a;
        Object context = root.getContext();
        e.l(eVar, context instanceof y ? (y) context : null, "anchorlive.bottom.tools.vote", viewFindViewById, textView, null, 16, null);
    }

    @Override // e72.l
    public void F(int i16) {
    }

    @Override // e72.o
    public void c() throws JSONException {
        if (this.f446513h) {
            e.f422337a.j(this.f446515m, false);
            this.f446513h = false;
        }
        this.f446509d.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_live_vote), Integer.valueOf(R.string.ej_));
    }

    @Override // e72.o
    public void e() {
        this.f446509d.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) {
        this.f446509d.performClick();
    }

    @Override // e72.o
    public boolean g() {
        return ((v0) this.f446511f.P0(v0.class)).Q && (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("FinderLiveVotingSwitch", 0) == 1);
    }

    @Override // zk2.r6
    public View i() {
        return this.f446509d.findViewById(R.id.p97);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f446509d.findViewById(R.id.fqi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    @Override // e72.o
    public int type() {
        return 2;
    }

    @Override // e72.o
    public boolean u() {
        return !k4.f304092a.A1();
    }
}
