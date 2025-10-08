package zy4;

import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiNormalResultFragment;
import cz4.k2;
import d05.z;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class d implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSMultiNormalResultFragment f448293d;

    public d(FTSMultiNormalResultFragment fTSMultiNormalResultFragment) {
        this.f448293d = fTSMultiNormalResultFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment$onCreateView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FragmentActivity activity = this.f448293d.getActivity();
        o.d(activity);
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((k2) zVar.a((AppCompatActivity) activity).a(k2.class)).B3();
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment$onCreateView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
