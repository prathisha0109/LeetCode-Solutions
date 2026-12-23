/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* reverseBetween(struct ListNode* head, int left, int right) {
     if(left==right || head==NULL || head->next==NULL)return head;
    struct ListNode dummy;
    dummy.next=head;
    struct ListNode* prev=&dummy;
    for(int i=1;i<left;i++)
    {
        prev=prev->next;
        head=head->next;
    }
    struct ListNode *savenext,*updatenext=NULL;
    for(int i=0;i<=right-left;i++)
    {
        savenext=head->next;
        head->next=updatenext;
        updatenext=head;
        head=savenext;
    }//head w savenext bech ye5ou el 5  wel update bech  ye5ou 4
        savenext=prev->next;
        prev->next=updatenext;
        savenext->next=head;
        return dummy.next;
}