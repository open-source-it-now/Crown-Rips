.class public final synthetic LH7/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic a:LV6/s;

.field public final synthetic b:Lp5/c;

.field public final synthetic c:LH7/e;


# direct methods
.method public synthetic constructor <init>(LV6/s;Lp5/c;LH7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH7/c;->a:LV6/s;

    .line 5
    .line 6
    iput-object p2, p0, LH7/c;->b:Lp5/c;

    .line 7
    .line 8
    iput-object p3, p0, LH7/c;->c:LH7/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH7/c;->a:LV6/s;

    .line 2
    .line 3
    iget-object v1, p0, LH7/c;->b:Lp5/c;

    .line 4
    .line 5
    iget-object p0, p0, LH7/c;->c:LH7/e;

    .line 6
    .line 7
    invoke-static {v0, v1, p0, p1}, LH7/e;->m(LV6/s;Lp5/c;LH7/e;Lcom/google/android/gms/tasks/Task;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
