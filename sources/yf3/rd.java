package yf3;

import android.graphics.Bitmap;
import android.widget.Button;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class rd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f435908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f435909f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(ud udVar, Bitmap bitmap, String str, Continuation continuation) {
        super(2, continuation);
        this.f435907d = udVar;
        this.f435908e = bitmap;
        this.f435909f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rd(this.f435907d, this.f435908e, this.f435909f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        rd rdVar = (rd) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rdVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        ud udVar = this.f435907d;
        udVar.F3().getPreviewPhotoImg().setImageBitmap(this.f435908e);
        ImageView previewPhotoImg = udVar.F3().getPreviewPhotoImg();
        String str = this.f435909f;
        previewPhotoImg.setOnClickListener(new qd(udVar, str));
        udVar.F3().setShowAddPhotoLayout(false);
        udVar.f436004q = str;
        Button button = (Button) ((oh5.n) udVar.f435998h).getValue();
        if (button != null) {
            button.setEnabled(true);
        }
        return oh5.f0.f319900a;
    }
}
