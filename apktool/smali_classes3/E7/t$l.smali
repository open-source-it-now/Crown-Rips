.class public final LE7/t$l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/t;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/ref/WeakReference;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:LE7/t;


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;LE7/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/t$l;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    iput-object p2, p0, LE7/t$l;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LE7/t$l;->c:LE7/t;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroid/hardware/SensorEvent;)V
    .locals 5

    .line 1
    const-string v0, "sensorEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE7/t$l;->a:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lh7/c;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v1, p0, LE7/t$l;->b:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v2, p0, LE7/t$l;->c:LE7/t;

    .line 19
    .line 20
    invoke-static {v2}, LE7/t;->o(LE7/t;)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    iget-object v2, p0, LE7/t$l;->c:LE7/t;

    .line 28
    .line 29
    iget-object v4, p1, Landroid/hardware/SensorEvent;->values:[F

    .line 30
    .line 31
    aget v4, v4, v3

    .line 32
    .line 33
    float-to-int v4, v4

    .line 34
    add-int/lit8 v4, v4, -0x1

    .line 35
    .line 36
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-static {v2, v4}, LE7/t;->p(LE7/t;Ljava/lang/Integer;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    new-instance v2, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v4, p1, Landroid/hardware/SensorEvent;->values:[F

    .line 49
    .line 50
    aget v4, v4, v3

    .line 51
    .line 52
    iget-object p0, p0, LE7/t$l;->c:LE7/t;

    .line 53
    .line 54
    invoke-static {p0}, LE7/t;->o(LE7/t;)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-eqz p0, :cond_1

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object p0, p1, Landroid/hardware/SensorEvent;->values:[F

    .line 66
    .line 67
    aget p0, p0, v3

    .line 68
    .line 69
    float-to-int p0, p0

    .line 70
    add-int/lit8 p0, p0, -0x1

    .line 71
    .line 72
    :goto_0
    int-to-float p0, p0

    .line 73
    sub-float/2addr v4, p0

    .line 74
    float-to-double p0, v4

    .line 75
    const-string v3, "steps"

    .line 76
    .line 77
    invoke-virtual {v2, v3, p0, p1}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1, v2}, Lh7/c;->i(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/hardware/SensorEvent;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE7/t$l;->a(Landroid/hardware/SensorEvent;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method
