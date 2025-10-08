package yp;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public abstract class s extends r {

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f438268c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(EmojiInfo emojiInfo, View view) {
        super(emojiInfo);
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(view, "view");
        this.f438268c = new WeakReference(view);
        r rVar = (r) view.getTag(R.id.dbt);
        if (rVar != null) {
            rVar.a();
        }
        view.setTag(R.id.dbt, this);
    }

    @Override // yp.r
    public void a() {
        super.a();
        WeakReference weakReference = this.f438268c;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.setTag(R.id.dbt, null);
        }
        this.f438268c = null;
    }
}
