package yu4;

import android.database.DataSetObserver;
import com.tencent.wcdb.AbstractCursor;

/* loaded from: classes10.dex */
public class f extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f439812a;

    public f(g gVar) {
        this.f439812a = gVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        ((AbstractCursor) this.f439812a).mPos = -1;
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        ((AbstractCursor) this.f439812a).mPos = -1;
    }
}
