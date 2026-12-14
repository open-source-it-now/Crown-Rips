.class public final Lcom/facebook/react/views/image/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/views/image/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/views/image/c$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lcom/facebook/react/views/image/c;
    .locals 1

    .line 1
    if-eqz p1, :cond_8

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, -0x37b2634c

    .line 8
    .line 9
    .line 10
    if-eq p0, v0, :cond_6

    .line 11
    .line 12
    if-eqz p0, :cond_5

    .line 13
    .line 14
    const v0, 0x2dddaf

    .line 15
    .line 16
    .line 17
    if-eq p0, v0, :cond_4

    .line 18
    .line 19
    const v0, 0x33af38

    .line 20
    .line 21
    .line 22
    if-eq p0, v0, :cond_2

    .line 23
    .line 24
    const v0, 0x683094a

    .line 25
    .line 26
    .line 27
    if-eq p0, v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string p0, "scale"

    .line 31
    .line 32
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    sget-object p0, Lcom/facebook/react/views/image/c;->d:Lcom/facebook/react/views/image/c;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    const-string p0, "none"

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_3

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    sget-object p0, Lcom/facebook/react/views/image/c;->e:Lcom/facebook/react/views/image/c;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_4
    const-string p0, "auto"

    .line 55
    .line 56
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_8

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_5
    const-string p0, ""

    .line 64
    .line 65
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-nez p0, :cond_8

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_6
    const-string p0, "resize"

    .line 73
    .line 74
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-nez p0, :cond_7

    .line 79
    .line 80
    :goto_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v0, "Invalid resize method: \'"

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string p1, "\'"

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    const-string p1, "ReactNative"

    .line 103
    .line 104
    invoke-static {p1, p0}, LJ1/a;->F(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lcom/facebook/react/views/image/c;->b:Lcom/facebook/react/views/image/c;

    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_7
    sget-object p0, Lcom/facebook/react/views/image/c;->c:Lcom/facebook/react/views/image/c;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_8
    sget-object p0, Lcom/facebook/react/views/image/c;->b:Lcom/facebook/react/views/image/c;

    .line 114
    .line 115
    return-object p0
.end method
