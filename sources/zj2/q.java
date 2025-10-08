package zj2;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import oh5.f0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f445260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f445261e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, Bitmap bitmap) {
        super(0);
        this.f445260d = sVar;
        this.f445261e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f445260d;
        sVar.f445266g.setImageBitmap(this.f445261e);
        float width = r2.getWidth() / r2.getHeight();
        View view = sVar.f445264e;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        View view2 = sVar.f445263d;
        if (width > 1.0f) {
            layoutParams.width = (int) view2.getContext().getResources().getDimension(R.dimen.f36488c7);
            layoutParams.height = (int) view2.getContext().getResources().getDimension(R.dimen.by);
        } else {
            layoutParams.width = (int) view2.getContext().getResources().getDimension(R.dimen.by);
            layoutParams.height = (int) view2.getContext().getResources().getDimension(R.dimen.f36488c7);
        }
        view.setLayoutParams(layoutParams);
        return f0.f319900a;
    }
}
