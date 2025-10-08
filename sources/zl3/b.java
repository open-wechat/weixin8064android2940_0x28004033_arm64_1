package zl3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.j0;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class b extends UIComponent {

    /* renamed from: d */
    public final j0 f446162d;

    /* renamed from: e */
    public boolean f446163e;

    /* renamed from: f */
    public long f446164f;

    /* renamed from: g */
    public final HashSet f446165g;

    /* renamed from: h */
    public final ArrayList f446166h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446162d = new j0();
        this.f446163e = true;
        this.f446164f = Database.DictDefaultMatchValue;
        this.f446165g = new HashSet();
        this.f446166h = new ArrayList();
    }

    public final void clear() {
        this.f446165g.clear();
        this.f446166h.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f446166h.clear();
        this.f446165g.clear();
    }
}
