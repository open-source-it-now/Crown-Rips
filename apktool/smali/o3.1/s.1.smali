.class public final Lo3/s;
.super Lo3/J;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo3/s$b;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lo3/s;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Lo3/s$b;


# instance fields
.field private final e:Ljava/lang/String;

.field private final f:Lcom/facebook/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo3/s$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo3/s$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo3/s;->i:Lo3/s$b;

    .line 8
    .line 9
    new-instance v0, Lo3/s$a;

    .line 10
    .line 11
    invoke-direct {v0}, Lo3/s$a;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lo3/s;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1}, Lo3/J;-><init>(Landroid/os/Parcel;)V

    .line 5
    const-string p1, "instagram_login"

    iput-object p1, p0, Lo3/s;->e:Ljava/lang/String;

    .line 6
    sget-object p1, Lcom/facebook/l;->q:Lcom/facebook/l;

    iput-object p1, p0, Lo3/s;->f:Lcom/facebook/l;

    return-void
.end method

.method public constructor <init>(Lo3/v;)V
    .locals 1

    const-string v0, "loginClient"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lo3/J;-><init>(Lo3/v;)V

    .line 2
    const-string p1, "instagram_login"

    iput-object p1, p0, Lo3/s;->e:Ljava/lang/String;

    .line 3
    sget-object p1, Lcom/facebook/l;->q:Lcom/facebook/l;

    iput-object p1, p0, Lo3/s;->f:Lcom/facebook/l;

    return-void
.end method


# virtual methods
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
    iget-object p0, p0, Lo3/s;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public o(Lo3/v$e;)I
    .locals 14

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo3/v;->s:Lo3/v$c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lo3/v$c;->a()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    invoke-virtual {p0}, Lo3/F;->d()Lo3/v;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lo3/v;->j()Landroidx/fragment/app/j;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-virtual {p1}, Lo3/v$e;->b()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p1}, Lo3/v$e;->q()Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {p1}, Lo3/v$e;->w()Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-virtual {p1}, Lo3/v$e;->t()Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    invoke-virtual {p1}, Lo3/v$e;->h()Lo3/e;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    if-nez v7, :cond_1

    .line 48
    .line 49
    sget-object v7, Lo3/e;->b:Lo3/e;

    .line 50
    .line 51
    :cond_1
    invoke-virtual {p1}, Lo3/v$e;->c()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {p0, v8}, Lo3/F;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-virtual {p1}, Lo3/v$e;->d()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    invoke-virtual {p1}, Lo3/v$e;->o()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    invoke-virtual {p1}, Lo3/v$e;->s()Z

    .line 68
    .line 69
    .line 70
    move-result v11

    .line 71
    invoke-virtual {p1}, Lo3/v$e;->u()Z

    .line 72
    .line 73
    .line 74
    move-result v12

    .line 75
    invoke-virtual {p1}, Lo3/v$e;->F()Z

    .line 76
    .line 77
    .line 78
    move-result v13

    .line 79
    invoke-static/range {v1 .. v13}, Le3/M;->k(Landroid/content/Context;Ljava/lang/String;Ljava/util/Collection;Ljava/lang/String;ZZLo3/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)Landroid/content/Intent;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string v1, "e2e"

    .line 84
    .line 85
    invoke-virtual {p0, v1, v4}, Lo3/F;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Lo3/v$c;->b()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {p0, p1, v0}, Lo3/J;->A(Landroid/content/Intent;I)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    return p0
.end method

.method public t()Lcom/facebook/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lo3/s;->f:Lcom/facebook/l;

    .line 2
    .line 3
    return-object p0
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
    return-void
.end method
