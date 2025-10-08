package zd2;

import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.ku1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class u4 extends ConcurrentLinkedQueue {
    public final void d(int i16) {
        int size = super.size();
        if (i16 > size) {
            i16 = size;
        }
        int i17 = 1;
        if (1 > i16) {
            return;
        }
        while (true) {
            poll();
            if (i17 == i16) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final oh5.l e(int i16) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        int size = super.size();
        if (i16 > size) {
            i16 = size;
        }
        int i17 = 1;
        if (1 <= i16) {
            while (true) {
                Object objPoll = poll();
                if (objPoll != null) {
                    if (objPoll instanceof ku1) {
                        linkedList.add(objPoll);
                    } else if (objPoll instanceof xa1) {
                        linkedList2.add(objPoll);
                    }
                }
                if (i17 == i16) {
                    break;
                }
                i17++;
            }
        }
        return new oh5.l(linkedList, linkedList2);
    }
}
