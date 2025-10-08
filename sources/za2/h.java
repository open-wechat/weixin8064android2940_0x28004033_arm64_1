package za2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f443071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f443072e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Bitmap bitmap, l lVar) {
        super(0);
        this.f443071d = bitmap;
        this.f443072e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f443071d;
        if (bitmap != null) {
            l lVar = this.f443072e;
            ImageView anchorAudioCoverView = lVar.getAnchorAudioCoverView();
            if (anchorAudioCoverView != null) {
                anchorAudioCoverView.setImageDrawable(new BitmapDrawable(lVar.getContext().getResources(), bitmap));
            }
            lVar.getPluginAbility().Y().A(bitmap);
        } else {
            m2.j("MicroMsg.LiveCoreAnchor", "fillAudioModeView resource is null!", null);
        }
        return f0.f319900a;
    }
}
