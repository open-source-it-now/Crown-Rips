.class public Lo3/V;
.super Lo3/U;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo3/V$a;,
        Lo3/V$c;,
        Lo3/V$d;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lo3/V;",
            ">;"
        }
    .end annotation
.end field

.field public static final p:Lo3/V$c;


# instance fields
.field private f:Le3/Z;

.field private i:Ljava/lang/String;

.field private final n:Ljava/lang/String;

.field private final o:Lcom/facebook/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo3/V$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo3/V$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo3/V;->p:Lo3/V$c;

    .line 8
    .line 9
    new-instance v0, Lo3/V$b;

    .line 10
    .line 11
    invoke-direct {v0}, Lo3/V$b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lo3/V;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1}, Lo3/U;-><init>(Landroid/os/Parcel;)V

    .line 5
    const-string v0, "web_view"

    iput-object v0, p0, Lo3/V;->n:Ljava/lang/String;

    .line 6
    sget-object v0, Lcom/facebook/l;->f:Lcom/facebook/l;

    iput-object v0, p0, Lo3/V;->o:Lcom/facebook/l;

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lo3/V;->i:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lo3/v;)V
    .locals 1

    const-string v0, "loginClient"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lo3/U;-><init>(Lo3/v;)V

    .line 2
    const-string p1, "web_view"

    iput-object p1, p0, Lo3/V;->n:Ljava/lang/String;

    .line 3
    sget-object p1, Lcom/facebook/l;->f:Lcom/facebook/l;

    iput-object p1, p0, Lo3/V;->o:Lcom/facebook/l;

    return-void
.end method


# virtual methods
.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo3/V;->f:Le3/Z;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Le3/Z;->cancel()V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lo3/V;->f:Le3/Z;

    .line 12
    .line 13
    :cond_1
    return-void
.end method

.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public f()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lo3/V;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public i()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public o(Lo3/v$e;)I
    .locals 8

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lo3/U;->q(Lo3/v$e;)Landroid/os/Bundle;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0, p1}, Lo3/U;->p(Landroid/os/Bundle;Lo3/v$e;)Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    new-instance v0, Lo3/V$e;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, Lo3/V$e;-><init>(Lo3/V;Lo3/v$e;)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lo3/v;->s:Lo3/v$c;

    .line 20
    .line 21
    invoke-virtual {v1}, Lo3/v$c;->a()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Lo3/V;->i:Ljava/lang/String;

    .line 26
    .line 27
    const-string v2, "e2e"

    .line 28
    .line 29
    invoke-virtual {p0, v2, v1}, Lo3/F;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lo3/F;->d()Lo3/v;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lo3/v;->j()Landroidx/fragment/app/j;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-nez v3, :cond_0

    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    return p0

    .line 44
    :cond_0
    invoke-static {v3}, Le3/U;->Y(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    new-instance v1, Lo3/V$a;

    .line 49
    .line 50
    invoke-virtual {p1}, Lo3/v$e;->b()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    move-object v2, p0

    .line 55
    move-object v6, p1

    .line 56
    invoke-direct/range {v1 .. v6}, Lo3/V$a;-><init>(Lo3/V;Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Lo3/v$e;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, v2, Lo3/V;->i:Ljava/lang/String;

    .line 60
    .line 61
    const-string p1, "null cannot be cast to non-null type kotlin.String"

    .line 62
    .line 63
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p0}, Lo3/V$a;->m(Ljava/lang/String;)Lo3/V$a;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0, v7}, Lo3/V$a;->p(Z)Lo3/V$a;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {v6}, Lo3/v$e;->d()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0, p1}, Lo3/V$a;->k(Ljava/lang/String;)Lo3/V$a;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {v6}, Lo3/v$e;->m()Lo3/u;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0, p1}, Lo3/V$a;->q(Lo3/u;)Lo3/V$a;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {v6}, Lo3/v$e;->n()Lo3/H;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p0, p1}, Lo3/V$a;->r(Lo3/H;)Lo3/V$a;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {v6}, Lo3/v$e;->u()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {p0, p1}, Lo3/V$a;->o(Z)Lo3/V$a;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {v6}, Lo3/v$e;->F()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-virtual {p0, p1}, Lo3/V$a;->s(Z)Lo3/V$a;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {p0, v0}, Le3/Z$a;->h(Le3/Z$d;)Le3/Z$a;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {p0}, Le3/Z$a;->a()Le3/Z;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    iput-object p0, v2, Lo3/V;->f:Le3/Z;

    .line 123
    .line 124
    new-instance p0, Le3/n;

    .line 125
    .line 126
    invoke-direct {p0}, Le3/n;-><init>()V

    .line 127
    .line 128
    .line 129
    const/4 p1, 0x1

    .line 130
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->setRetainInstance(Z)V

    .line 131
    .line 132
    .line 133
    iget-object v0, v2, Lo3/V;->f:Le3/Z;

    .line 134
    .line 135
    invoke-virtual {p0, v0}, Le3/n;->q(Landroid/app/Dialog;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v3}, Landroidx/fragment/app/j;->getSupportFragmentManager()Landroidx/fragment/app/w;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    const-string v1, "FacebookDialogFragment"

    .line 143
    .line 144
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/e;->show(Landroidx/fragment/app/w;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    return p1
.end method

.method public s()Lcom/facebook/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lo3/V;->o:Lcom/facebook/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final w(Lo3/v$e;Landroid/os/Bundle;Lcom/facebook/z;)V
    .locals 1

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lo3/U;->u(Lo3/v$e;Landroid/os/Bundle;Lcom/facebook/z;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    .line 1
    const-string v0, "dest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lo3/F;->writeToParcel(Landroid/os/Parcel;I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lo3/V;->i:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
