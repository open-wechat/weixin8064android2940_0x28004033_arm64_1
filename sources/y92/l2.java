package y92;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l2 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f433100h;

    /* renamed from: i, reason: collision with root package name */
    public View f433101i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f433102m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f433103n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f433104o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f433105p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(Context context, com.tencent.mm.plugin.finder.live.plugin.i basePlugin, di5.a confirmBlock) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        kotlin.jvm.internal.o.g(confirmBlock, "confirmBlock");
        this.f433100h = confirmBlock;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.f45015dl0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f433101i = rootView;
        View viewFindViewById = rootView.findViewById(R.id.b5i);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f433103n = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.c9z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f433104o = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.gz9);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f433102m = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.sae);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f433105p = (TextView) viewFindViewById4;
        TextView textView = this.f433102m;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerTextView");
            throw null;
        }
        sj.a(textView);
        TextView textView2 = this.f433103n;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        sj.a(textView2);
        TextView textView3 = this.f433104o;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("confirmBtn");
            throw null;
        }
        sj.a(textView3);
        TextView textView4 = this.f433103n;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        textView4.setOnClickListener(this);
        TextView textView5 = this.f433104o;
        if (textView5 != null) {
            textView5.setOnClickListener(this);
        } else {
            kotlin.jvm.internal.o.o("confirmBtn");
            throw null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveVoiceRoomModeConfirmPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.b5i) {
            a();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.c9z) {
            this.f433100h.invoke();
            a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveVoiceRoomModeConfirmPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
