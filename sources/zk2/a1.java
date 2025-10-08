package zk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGiftTextView f445376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f445377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f445378f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f445379g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f445380h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f445381i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(FinderLiveGiftTextView finderLiveGiftTextView, View view, kotlin.jvm.internal.c0 c0Var, Continuation continuation, TextView textView, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f445376d = finderLiveGiftTextView;
        this.f445377e = view;
        this.f445378f = c0Var;
        this.f445379g = continuation;
        this.f445380h = textView;
        this.f445381i = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        this.f445376d.setAlpha(fFloatValue);
        if (fFloatValue == 1.0f) {
            this.f445377e.getLayoutParams().width = -2;
            kotlin.jvm.internal.c0 c0Var = this.f445378f;
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                Result.Companion companion = Result.INSTANCE;
                this.f445379g.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            }
        } else if (fFloatValue > 0.5f) {
            float f16 = this.f445381i.f292775d;
            TextView textView = this.f445380h;
            textView.setTextSize(2, f16);
            textView.setText(textView.getContext().getResources().getString(R.string.eei));
        }
        return oh5.f0.f319900a;
    }
}
