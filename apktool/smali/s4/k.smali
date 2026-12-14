.class public final Ls4/k;
.super Ls4/e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls4/k$a;,
        Ls4/k$c;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Ls4/k;",
            ">;"
        }
    .end annotation
.end field

.field public static final n:Ls4/k$c;


# instance fields
.field private final i:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ls4/k$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ls4/k$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ls4/k;->n:Ls4/k$c;

    .line 8
    .line 9
    new-instance v0, Ls4/k$b;

    .line 10
    .line 11
    invoke-direct {v0}, Ls4/k$b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ls4/k;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1}, Ls4/e;-><init>(Landroid/os/Parcel;)V

    .line 5
    sget-object v0, Ls4/j$a;->g:Ls4/j$a$a;

    invoke-virtual {v0, p1}, Ls4/j$a$a;->a(Landroid/os/Parcel;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->T0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ls4/k;->i:Ljava/util/List;

    return-void
.end method

.method private constructor <init>(Ls4/k$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ls4/e;-><init>(Ls4/e$a;)V

    .line 3
    invoke-virtual {p1}, Ls4/k$a;->q()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->T0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ls4/k;->i:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ls4/k$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ls4/k;-><init>(Ls4/k$a;)V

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

.method public final h()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/k;->i:Ljava/util/List;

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
    sget-object v0, Ls4/j$a;->g:Ls4/j$a$a;

    .line 10
    .line 11
    iget-object p0, p0, Ls4/k;->i:Ljava/util/List;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2, p0}, Ls4/j$a$a;->b(Landroid/os/Parcel;ILjava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
