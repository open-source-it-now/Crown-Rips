.class public final Ly9/O;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly9/O$a;
    }
.end annotation


# static fields
.field public static final a:Ly9/O;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly9/O;

    .line 2
    .line 3
    invoke-direct {v0}, Ly9/O;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly9/O;->a:Ly9/O;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lf9/c$c;)LL8/f;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, -0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object p0, Ly9/O$a;->d:[I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    aget p0, p0, p1

    .line 12
    .line 13
    :goto_0
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    sget-object p0, LL8/f;->b:LL8/f;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget-object p0, LL8/f;->i:LL8/f;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_1
    sget-object p0, LL8/f;->f:LL8/f;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_2
    sget-object p0, LL8/f;->e:LL8/f;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_3
    sget-object p0, LL8/f;->d:LL8/f;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_4
    sget-object p0, LL8/f;->c:LL8/f;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_5
    sget-object p0, LL8/f;->b:LL8/f;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Lf9/l;)LL8/E;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, -0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object p0, Ly9/O$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    aget p0, p0, p1

    .line 12
    .line 13
    :goto_0
    const/4 p1, 0x1

    .line 14
    if-eq p0, p1, :cond_4

    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    if-eq p0, p1, :cond_3

    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    if-eq p0, p1, :cond_2

    .line 21
    .line 22
    const/4 p1, 0x4

    .line 23
    if-eq p0, p1, :cond_1

    .line 24
    .line 25
    sget-object p0, LL8/E;->b:LL8/E;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object p0, LL8/E;->c:LL8/E;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_2
    sget-object p0, LL8/E;->e:LL8/E;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_3
    sget-object p0, LL8/E;->d:LL8/E;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_4
    sget-object p0, LL8/E;->b:LL8/E;

    .line 38
    .line 39
    return-object p0
.end method

.method public final c(Lf9/r$b$c;)LC9/N0;
    .locals 2

    .line 1
    const-string p0, "projection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Ly9/O$a;->g:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    aget p0, p0, v0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p0, v0, :cond_3

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p0, v0, :cond_2

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p0, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-eq p0, v0, :cond_0

    .line 25
    .line 26
    new-instance p0, Ll8/k;

    .line 27
    .line 28
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v1, "Only IN, OUT and INV are supported. Actual argument: "

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_1
    sget-object p0, LC9/N0;->e:LC9/N0;

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_2
    sget-object p0, LC9/N0;->i:LC9/N0;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_3
    sget-object p0, LC9/N0;->f:LC9/N0;

    .line 62
    .line 63
    return-object p0
.end method

.method public final d(Lf9/t$c;)LC9/N0;
    .locals 0

    .line 1
    const-string p0, "variance"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Ly9/O$a;->f:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p0, p0, p1

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    if-eq p0, p1, :cond_2

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    if-eq p0, p1, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x3

    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    sget-object p0, LC9/N0;->e:LC9/N0;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Ll8/k;

    .line 27
    .line 28
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    sget-object p0, LC9/N0;->i:LC9/N0;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    sget-object p0, LC9/N0;->f:LC9/N0;

    .line 36
    .line 37
    return-object p0
.end method
