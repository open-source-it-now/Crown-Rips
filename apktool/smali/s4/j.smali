.class public final Ls4/j;
.super Ls4/h;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls4/j$a;,
        Ls4/j$c;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Ls4/j;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Ls4/j$c;


# instance fields
.field private final b:Landroid/graphics/Bitmap;

.field private final c:Landroid/net/Uri;

.field private final d:Z

.field private final e:Ljava/lang/String;

.field private final f:Ls4/h$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ls4/j$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ls4/j$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ls4/j;->i:Ls4/j$c;

    .line 8
    .line 9
    new-instance v0, Ls4/j$b;

    .line 10
    .line 11
    invoke-direct {v0}, Ls4/j$b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ls4/j;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0, p1}, Ls4/h;-><init>(Landroid/os/Parcel;)V

    .line 9
    sget-object v0, Ls4/h$b;->a:Ls4/h$b;

    iput-object v0, p0, Ls4/j;->f:Ls4/h$b;

    .line 10
    const-class v0, Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    iput-object v0, p0, Ls4/j;->b:Landroid/graphics/Bitmap;

    .line 11
    const-class v0, Landroid/net/Uri;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/net/Uri;

    iput-object v0, p0, Ls4/j;->c:Landroid/net/Uri;

    .line 12
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Ls4/j;->d:Z

    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ls4/j;->e:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Ls4/j$a;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1}, Ls4/h;-><init>(Ls4/h$a;)V

    .line 3
    sget-object v0, Ls4/h$b;->a:Ls4/h$b;

    iput-object v0, p0, Ls4/j;->f:Ls4/h$b;

    .line 4
    invoke-virtual {p1}, Ls4/j$a;->e()Landroid/graphics/Bitmap;

    move-result-object v0

    iput-object v0, p0, Ls4/j;->b:Landroid/graphics/Bitmap;

    .line 5
    invoke-virtual {p1}, Ls4/j$a;->g()Landroid/net/Uri;

    move-result-object v0

    iput-object v0, p0, Ls4/j;->c:Landroid/net/Uri;

    .line 6
    invoke-virtual {p1}, Ls4/j$a;->h()Z

    move-result v0

    iput-boolean v0, p0, Ls4/j;->d:Z

    .line 7
    invoke-virtual {p1}, Ls4/j$a;->f()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ls4/j;->e:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ls4/j$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ls4/j;-><init>(Ls4/j$a;)V

    return-void
.end method


# virtual methods
.method public b()Ls4/h$b;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/j;->f:Ls4/h$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/j;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/j;->e:Ljava/lang/String;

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

.method public final e()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/j;->c:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ls4/j;->d:Z

    .line 2
    .line 3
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
    iget-object p2, p0, Ls4/j;->b:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Ls4/j;->c:Landroid/net/Uri;

    .line 16
    .line 17
    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 18
    .line 19
    .line 20
    iget-boolean p2, p0, Ls4/j;->d:Z

    .line 21
    .line 22
    int-to-byte p2, p2

    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Ls4/j;->e:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
