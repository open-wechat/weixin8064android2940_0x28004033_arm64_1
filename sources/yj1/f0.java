package yj1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wechat.mm.biz.y2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public final class f0 extends wm.a {

    /* renamed from: e */
    public final Fragment f437197e;

    /* renamed from: f */
    public final ArrayList f437198f;

    /* renamed from: g */
    public final HashMap f437199g;

    /* renamed from: h */
    public y f437200h;

    /* renamed from: i */
    public x f437201i;

    public f0(Fragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f437197e = fragment;
        this.f437198f = new ArrayList();
        this.f437199g = new HashMap();
    }

    public static final void y(f0 f0Var, xj1.e eVar) {
        int iNextIndex;
        HashMap map = f0Var.f437199g;
        xj1.e eVar2 = (xj1.e) map.get(eVar.field_sessionId);
        ArrayList arrayList = f0Var.f437198f;
        int iA0 = ph5.n0.a0(arrayList, eVar2);
        if (iA0 >= 0) {
            arrayList.remove(iA0);
            f0Var.notifyItemRemoved(iA0);
        }
        eVar.D0();
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else {
                if (((xj1.e) listIterator.previous()).field_placedFlag > 0) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        int i16 = iNextIndex >= 0 ? iNextIndex + 1 : 0;
        arrayList.add(i16, eVar);
        f0Var.notifyItemInserted(i16);
        map.remove(eVar.field_sessionId);
        String field_sessionId = eVar.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        map.put(field_sessionId, eVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f437198f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        wm.j holder = (wm.j) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder instanceof w) {
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            Object obj = this.f437198f.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            xj1.e eVar = (xj1.e) obj;
            holder.f20435i = eVar;
            w wVar = (w) holder;
            MMRoundCornerImageView mMRoundCornerImageView = wVar.f437255n;
            oh5.l lVar = null;
            mMRoundCornerImageView.setImageDrawable(null);
            if (kotlin.jvm.internal.o.b(eVar.field_sessionId, "bizfansnofiticationholder@bizfansmsg")) {
                mMRoundCornerImageView.setRadius(is4.a.a(itemView.getContext(), 4.8f));
                mMRoundCornerImageView.setImageResource(R.raw.biz_fans_notification_holder_avatar);
            } else {
                x05.a.a(mMRoundCornerImageView, eVar.field_sessionId);
            }
            wVar.f437256o.setText(zj1.l.b(String.valueOf(eVar.X)));
            wVar.f437257p.setText(eVar.y0());
            int i17 = eVar.field_status;
            if (i17 == 1) {
                lVar = new oh5.l(Integer.valueOf(R.raw.biz_fans_msg_state_sending), Integer.valueOf(R.color.tk));
            } else if (i17 == 5) {
                lVar = new oh5.l(Integer.valueOf(R.raw.msg_state_failed), Integer.valueOf(R.color.ac));
            }
            boolean z16 = false;
            if (lVar != null) {
                WeImageView weImageView = wVar.f437258q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(weImageView, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(weImageView, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter", "onBindViewHolder", "(Lcom/tencent/mm/chatting/ConversationHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                weImageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(weImageView, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter", "onBindViewHolder", "(Lcom/tencent/mm/chatting/ConversationHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(weImageView, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                weImageView.setImageResource(((Number) lVar.f319907d).intValue());
                weImageView.setIconColor(weImageView.getResources().getColor(((Number) lVar.f319908e).intValue(), weImageView.getContext().getTheme()));
            } else {
                WeImageView weImageView2 = wVar.f437258q;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(weImageView2, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(Integer.valueOf(iIntValue2));
                Collections.reverse(arrayList4);
                ie0.a.d(weImageView2, arrayList4.toArray(), "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter", "onBindViewHolder", "(Lcom/tencent/mm/chatting/ConversationHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                weImageView2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(weImageView2, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter", "onBindViewHolder", "(Lcom/tencent/mm/chatting/ConversationHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(weImageView2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (eVar.field_placedFlag > 0 && !kotlin.jvm.internal.o.b(eVar.field_sessionId, "bizfansnofiticationholder@bizfansmsg")) {
                z16 = true;
            }
            if (z16) {
                itemView.setBackgroundResource(R.drawable.aj6);
            } else {
                itemView.setBackgroundResource(R.drawable.q2);
            }
            Context context = itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String strValueOf = String.valueOf(eVar.field_status == 1 ? context.getString(R.string.n43) : qp4.m1.f(context, eVar.field_updateTime, true));
            TextView textView = wVar.f437259r;
            textView.setText(strValueOf);
            wVar.f437261t.setVisibility(8);
            com.tencent.wechat.iam.biz.y.f203019b.b(y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_NOTIFY, new zj1.g(new z(holder, eVar, itemView)));
            wVar.f437260s.setVisibility(8);
            View viewFindViewById = itemView.findViewById(R.id.sfz);
            if (viewFindViewById != null) {
                viewFindViewById.setTag(R.id.sfy, eVar.X);
                viewFindViewById.setTag(R.id.sfw, eVar.y0());
                CharSequence text = textView.getText();
                if (text == null) {
                    text = "";
                }
                viewFindViewById.setTag(R.id.sfv, text);
                viewFindViewById.setTag(R.id.sfx, Integer.valueOf(eVar.field_unReadCount));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(this.f437197e.getContext()).inflate(R.layout.dye, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        w wVar = new w(viewInflate);
        View view = wVar.itemView;
        view.setOnLongClickListener(new c0(wVar, this, view));
        view.setOnClickListener(new d0(wVar, this, view));
        return wVar;
    }

    @Override // wm.a
    public List v() {
        return this.f437198f;
    }

    @Override // wm.a
    public void w(boolean z16, List convs) {
        kotlin.jvm.internal.o.g(convs, "convs");
        ah0.v.V(new e0(this, convs, z16));
    }

    @Override // wm.a
    public boolean x(String str, ht4.u0 u0Var) {
        if (str == null || u0Var == null) {
            return false;
        }
        Object obj = u0Var.f264845d;
        if (obj instanceof xj1.e) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.storage.BizFansConversation");
            ah0.v.V(new a0(u0Var, this));
        } else {
            if (!(obj instanceof xj1.a)) {
                return false;
            }
            ah0.v.V(new b0(this, u0Var));
        }
        return true;
    }
}
