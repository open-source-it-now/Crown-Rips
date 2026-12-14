.class public final Lo3/v$f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo3/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo3/v$f$a;,
        Lo3/v$f$c;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lo3/v$f;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:Lo3/v$f$c;


# instance fields
.field public final a:Lo3/v$f$a;

.field public final b:Lcom/facebook/a;

.field public final c:Lcom/facebook/n;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Lo3/v$e;

.field public i:Ljava/util/Map;

.field public n:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo3/v$f$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo3/v$f$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo3/v$f;->o:Lo3/v$f$c;

    .line 8
    .line 9
    new-instance v0, Lo3/v$f$b;

    .line 10
    .line 11
    invoke-direct {v0}, Lo3/v$f$b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lo3/v$f;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "error"

    :cond_0
    invoke-static {v0}, Lo3/v$f$a;->valueOf(Ljava/lang/String;)Lo3/v$f$a;

    move-result-object v0

    iput-object v0, p0, Lo3/v$f;->a:Lo3/v$f$a;

    .line 12
    const-class v0, Lcom/facebook/a;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/facebook/a;

    iput-object v0, p0, Lo3/v$f;->b:Lcom/facebook/a;

    .line 13
    const-class v0, Lcom/facebook/n;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/facebook/n;

    iput-object v0, p0, Lo3/v$f;->c:Lcom/facebook/n;

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lo3/v$f;->d:Ljava/lang/String;

    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lo3/v$f;->e:Ljava/lang/String;

    .line 16
    const-class v0, Lo3/v$e;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lo3/v$e;

    iput-object v0, p0, Lo3/v$f;->f:Lo3/v$e;

    .line 17
    invoke-static {p1}, Le3/U;->v0(Landroid/os/Parcel;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lo3/v$f;->i:Ljava/util/Map;

    .line 18
    invoke-static {p1}, Le3/U;->v0(Landroid/os/Parcel;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lo3/v$f;->n:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lo3/v$f;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Lo3/v$e;Lo3/v$f$a;Lcom/facebook/a;Lcom/facebook/n;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lo3/v$f;->f:Lo3/v$e;

    .line 5
    iput-object p3, p0, Lo3/v$f;->b:Lcom/facebook/a;

    .line 6
    iput-object p4, p0, Lo3/v$f;->c:Lcom/facebook/n;

    .line 7
    iput-object p5, p0, Lo3/v$f;->d:Ljava/lang/String;

    .line 8
    iput-object p2, p0, Lo3/v$f;->a:Lo3/v$f$a;

    .line 9
    iput-object p6, p0, Lo3/v$f;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lo3/v$e;Lo3/v$f$a;Lcom/facebook/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    const-string v0, "code"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    move-object v7, p5

    .line 2
    invoke-direct/range {v1 .. v7}, Lo3/v$f;-><init>(Lo3/v$e;Lo3/v$f$a;Lcom/facebook/a;Lcom/facebook/n;Ljava/lang/String;Ljava/lang/String;)V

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
    iget-object v0, p0, Lo3/v$f;->a:Lo3/v$f$a;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lo3/v$f;->b:Lcom/facebook/a;

    .line 16
    .line 17
    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lo3/v$f;->c:Lcom/facebook/n;

    .line 21
    .line 22
    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lo3/v$f;->d:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lo3/v$f;->e:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lo3/v$f;->f:Lo3/v$e;

    .line 36
    .line 37
    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lo3/v$f;->i:Ljava/util/Map;

    .line 41
    .line 42
    invoke-static {p1, p2}, Le3/U;->L0(Landroid/os/Parcel;Ljava/util/Map;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lo3/v$f;->n:Ljava/util/Map;

    .line 46
    .line 47
    invoke-static {p1, p0}, Le3/U;->L0(Landroid/os/Parcel;Ljava/util/Map;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
