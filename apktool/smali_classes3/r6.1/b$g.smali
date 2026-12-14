.class public final Lr6/b$g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr6/b;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lr6/b;


# direct methods
.method public constructor <init>(Lr6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr6/b$g;->a:Lr6/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p1, p1, v0

    .line 8
    .line 9
    check-cast p1, LV6/s;

    .line 10
    .line 11
    iget-object v0, p0, Lr6/b$g;->a:Lr6/b;

    .line 12
    .line 13
    invoke-virtual {v0}, Lh7/c;->a()LV6/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LV6/d;->z()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lr6/b$g;->a:Lr6/b;

    .line 24
    .line 25
    invoke-static {v1, v0}, Lr6/b;->p(Lr6/b;Landroid/content/Context;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "com.android.vending"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lr6/b$g;->a:Lr6/b;

    .line 39
    .line 40
    invoke-static {v0}, Lr6/b;->n(Lr6/b;)Lk5/b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lk5/b;->a()Lcom/google/android/gms/tasks/Task;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, Lr6/b$a;

    .line 49
    .line 50
    iget-object v2, p0, Lr6/b$g;->a:Lr6/b;

    .line 51
    .line 52
    invoke-direct {v1, p1, v2}, Lr6/b$a;-><init>(LV6/s;Lr6/b;)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Lr6/c;

    .line 56
    .line 57
    invoke-direct {v2, v1}, Lr6/c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v2}, Lcom/google/android/gms/tasks/Task;->addOnSuccessListener(Lcom/google/android/gms/tasks/OnSuccessListener;)Lcom/google/android/gms/tasks/Task;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v1, Lr6/b$b;

    .line 65
    .line 66
    iget-object p0, p0, Lr6/b$g;->a:Lr6/b;

    .line 67
    .line 68
    invoke-direct {v1, p1, p0}, Lr6/b$b;-><init>(LV6/s;Lr6/b;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->addOnFailureListener(Lcom/google/android/gms/tasks/OnFailureListener;)Lcom/google/android/gms/tasks/Task;

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    :goto_0
    iget-object p0, p0, Lr6/b$g;->a:Lr6/b;

    .line 76
    .line 77
    const-string v0, "not-play"

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    invoke-static {p0, v0, v1}, Lr6/b;->o(Lr6/b;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-interface {p1, p0}, LV6/s;->h(Ljava/util/Map;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lr6/b$g;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
