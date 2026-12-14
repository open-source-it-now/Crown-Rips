.class public final Ls4/n;
.super Ls4/e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls4/n$a;,
        Ls4/n$c;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Ls4/n;",
            ">;"
        }
    .end annotation
.end field

.field public static final q:Ls4/n$c;


# instance fields
.field private final i:Ljava/lang/String;

.field private final n:Ljava/lang/String;

.field private final o:Ls4/j;

.field private final p:Ls4/m;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ls4/n$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ls4/n$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ls4/n;->q:Ls4/n$c;

    .line 8
    .line 9
    new-instance v0, Ls4/n$b;

    .line 10
    .line 11
    invoke-direct {v0}, Ls4/n$b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ls4/n;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 2

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0, p1}, Ls4/e;-><init>(Landroid/os/Parcel;)V

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ls4/n;->i:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ls4/n;->n:Ljava/lang/String;

    .line 10
    new-instance v0, Ls4/j$a;

    invoke-direct {v0}, Ls4/j$a;-><init>()V

    invoke-virtual {v0, p1}, Ls4/j$a;->j(Landroid/os/Parcel;)Ls4/j$a;

    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ls4/j$a;->g()Landroid/net/Uri;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-virtual {v0}, Ls4/j$a;->e()Landroid/graphics/Bitmap;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ls4/j$a;->d()Ls4/j;

    move-result-object v0

    .line 13
    :goto_1
    iput-object v0, p0, Ls4/n;->o:Ls4/j;

    .line 14
    new-instance v0, Ls4/m$a;

    invoke-direct {v0}, Ls4/m$a;-><init>()V

    invoke-virtual {v0, p1}, Ls4/m$a;->g(Landroid/os/Parcel;)Ls4/m$a;

    move-result-object p1

    invoke-virtual {p1}, Ls4/m$a;->d()Ls4/m;

    move-result-object p1

    iput-object p1, p0, Ls4/n;->p:Ls4/m;

    return-void
.end method

.method private constructor <init>(Ls4/n$a;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1}, Ls4/e;-><init>(Ls4/e$a;)V

    .line 3
    invoke-virtual {p1}, Ls4/n$a;->o()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ls4/n;->i:Ljava/lang/String;

    .line 4
    invoke-virtual {p1}, Ls4/n$a;->p()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ls4/n;->n:Ljava/lang/String;

    .line 5
    invoke-virtual {p1}, Ls4/n$a;->q()Ls4/j;

    move-result-object v0

    iput-object v0, p0, Ls4/n;->o:Ls4/j;

    .line 6
    invoke-virtual {p1}, Ls4/n$a;->r()Ls4/m;

    move-result-object p1

    iput-object p1, p0, Ls4/n;->p:Ls4/m;

    return-void
.end method

.method public synthetic constructor <init>(Ls4/n$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ls4/n;-><init>(Ls4/n$a;)V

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

.method public final h()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()Ls4/j;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n;->o:Ls4/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k()Ls4/m;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n;->p:Ls4/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Ls4/e;->writeToParcel(Landroid/os/Parcel;I)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Ls4/n;->i:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Ls4/n;->n:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Ls4/n;->o:Ls4/j;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Ls4/n;->p:Ls4/m;

    .line 26
    .line 27
    invoke-virtual {p1, p0, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
