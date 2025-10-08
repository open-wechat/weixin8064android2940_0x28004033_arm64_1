package zl3;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.ringtone.uic.b3;
import com.tencent.mm.plugin.ringtone.uic.v;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import jm3.r;
import q80.r0;

/* loaded from: classes9.dex */
public final class m extends UIComponent {

    /* renamed from: d */
    public final oh5.g f446181d;

    /* renamed from: e */
    public final oh5.g f446182e;

    /* renamed from: f */
    public final oh5.g f446183f;

    /* renamed from: g */
    public WxRecyclerAdapter f446184g;

    /* renamed from: h */
    public final LinearLayoutManager f446185h;

    /* renamed from: i */
    public final l f446186i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446181d = oh5.h.a(new g(this));
        this.f446182e = oh5.h.a(new e(this));
        this.f446183f = oh5.h.a(new f(this));
        this.f446185h = new LinearLayoutManager(activity, 1, false);
        this.f446186i = new l(this, activity);
    }

    public final WxRefreshLayout B3() {
        Object value = ((oh5.n) this.f446182e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRefreshLayout) value;
    }

    public final WxRecyclerView C3() {
        Object value = ((oh5.n) this.f446183f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final void D3() {
        Object value = ((oh5.n) this.f446181d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/history/RingtoneHistoryInfo", "showNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ringtone/history/RingtoneHistoryInfo", "showNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        C3().setVisibility(8);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((b3) z.f207384a.a(activity).a(b3.class)).f149037f = 3;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        B3().setOnSimpleAction(new h(this));
        C3().setLayoutManager(this.f446185h);
        C3().setItemViewCacheSize(10);
        C3().N(new r(getActivity()));
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        z zVar = z.f207384a;
        Object objA = zVar.a(activity).a(v.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        WxRecyclerAdapter wxRecyclerAdapterT2 = r0.T2((r0) objA, false, 1, null);
        this.f446184g = wxRecyclerAdapterT2;
        wxRecyclerAdapterT2.f20415n = new j(this);
        wxRecyclerAdapterT2.E = this.f446186i;
        C3().setAdapter(this.f446184g);
        ComponentCallbacks2 context = getContext();
        y yVar = context instanceof y ? (y) context : null;
        if (yVar != null) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((b) zVar.a(activity2).a(b.class)).f446162d.observe(yVar, new d(this));
        }
        B3().getCommonConfig().f236614p = true;
        B3().getCommonConfig().f236615q = false;
        B3().setRefreshingState(false);
    }
}
