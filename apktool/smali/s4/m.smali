.class public final Ls4/m;
.super Ls4/h;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls4/m$a;,
        Ls4/m$c;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Ls4/m;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Ls4/m$c;


# instance fields
.field private final b:Landroid/net/Uri;

.field private final c:Ls4/h$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ls4/m$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ls4/m$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ls4/m;->d:Ls4/m$c;

    .line 8
    .line 9
    new-instance v0, Ls4/m$b;

    .line 10
    .line 11
    invoke-direct {v0}, Ls4/m$b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ls4/m;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0, p1}, Ls4/h;-><init>(Landroid/os/Parcel;)V

    .line 6
    sget-object v0, Ls4/h$b;->b:Ls4/h$b;

    iput-object v0, p0, Ls4/m;->c:Ls4/h$b;

    .line 7
    const-class v0, Landroid/net/Uri;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/net/Uri;

    iput-object p1, p0, Ls4/m;->b:Landroid/net/Uri;

    return-void
.end method

.method private constructor <init>(Ls4/m$a;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1}, Ls4/h;-><init>(Ls4/h$a;)V

    .line 3
    sget-object v0, Ls4/h$b;->b:Ls4/h$b;

    iput-object v0, p0, Ls4/m;->c:Ls4/h$b;

    .line 4
    invoke-virtual {p1}, Ls4/m$a;->e()Landroid/net/Uri;

    move-result-object p1

    iput-object p1, p0, Ls4/m;->b:Landroid/net/Uri;

    return-void
.end method

.method public synthetic constructor <init>(Ls4/m$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ls4/m;-><init>(Ls4/m$a;)V

    return-void
.end method


# virtual methods
.method public b()Ls4/h$b;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/m;->c:Ls4/h$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/m;->b:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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
    invoke-super {p0, p1, p2}, Ls4/h;->writeToParcel(Landroid/os/Parcel;I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Ls4/m;->b:Landroid/net/Uri;

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-virtual {p1, p0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
