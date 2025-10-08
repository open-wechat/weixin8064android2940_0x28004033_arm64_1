package zl4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tl4.n0;

/* loaded from: classes13.dex */
public class g extends a {
    public g(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        ((TextView) view.findViewById(R.id.ked)).setOnClickListener(new f(this));
    }

    @Override // zl4.a
    public int h() {
        return 30;
    }

    @Override // zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        m2.j("MicroMsg.Note.NoteTextItemHolder", "TextItemHolder position is " + getLayoutPosition(), null);
    }
}
