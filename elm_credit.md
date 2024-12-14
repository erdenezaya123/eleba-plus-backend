---
title: elm
language_tabs:
  - shell: Shell
  - http: HTTP
  - javascript: JavaScript
  - ruby: Ruby
  - python: Python
  - php: PHP
  - java: Java
  - go: Go
toc_footers: []
includes: []
search: true
code_clipboard: true
highlight_theme: darkula
headingLevel: 2
generator: "@tarslib/widdershins v4.0.23"

---

# elm

Base URLs:

# Authentication

# CreditController

## GET getTotalCreditByUserId

GET /Credit/totalNum

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|creditId|query|integer| 否 |none|
|deleted|query|integer| 否 |0:未删除 1:已删除|
|userId|query|string| 否 |none|
|channelType|query|integer| 否 |none|
|num|query|integer| 否 |none|
|createTime|query|string| 否 |none|
|expiredTime|query|string| 否 |none|

> 返回示例

```json
{
  "code": 0,
  "message": "",
  "result": 0
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|[CommonResultInteger](#schemacommonresultinteger)|

## GET getAvailableCreditByUserId

GET /Credit/availableCredit

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|creditId|query|integer| 否 |none|
|deleted|query|integer| 否 |0:未删除 1:已删除|
|userId|query|string| 否 |none|
|channelType|query|integer| 否 |none|
|num|query|integer| 否 |none|
|createTime|query|string| 否 |none|
|expiredTime|query|string| 否 |none|

> 返回示例

```json
{
  "code": 0,
  "message": "",
  "result": [
    {
      "creditId": 0,
      "deleted": 0,
      "userId": "",
      "channelType": 0,
      "num": 0,
      "createTime": "",
      "expiredTime": ""
    }
  ]
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|[CommonResultListCredit](#schemacommonresultlistcredit)|

## GET getCreditByUserId

GET /Credit/userId

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|creditId|query|integer| 否 |none|
|deleted|query|integer| 否 |0:未删除 1:已删除|
|userId|query|string| 否 |none|
|channelType|query|integer| 否 |none|
|num|query|integer| 否 |none|
|createTime|query|string| 否 |none|
|expiredTime|query|string| 否 |none|

> 返回示例

```json
{
  "code": 0,
  "message": "",
  "result": [
    {
      "creditId": 0,
      "deleted": 0,
      "userId": "",
      "channelType": 0,
      "num": 0,
      "createTime": "",
      "expiredTime": ""
    }
  ]
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|[CommonResultListCredit](#schemacommonresultlistcredit)|

## POST insertCredit

POST /Credit/userId

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|creditId|query|integer| 否 |none|
|deleted|query|integer| 否 |0:未删除 1:已删除|
|userId|query|string| 否 |none|
|channelType|query|integer| 否 |none|
|num|query|integer| 否 |none|
|createTime|query|string| 否 |none|
|expiredTime|query|string| 否 |none|

> 返回示例

```json
{
  "code": 0,
  "message": "",
  "result": 0
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|[CommonResultInteger](#schemacommonresultinteger)|

## GET getCreditByUserIdAndChannelType

GET /Credit/channelType

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|creditId|query|integer| 否 |none|
|deleted|query|integer| 否 |0:未删除 1:已删除|
|userId|query|string| 否 |none|
|channelType|query|integer| 否 |none|
|num|query|integer| 否 |none|
|createTime|query|string| 否 |none|
|expiredTime|query|string| 否 |none|

> 返回示例

```json
{
  "code": 0,
  "message": "",
  "result": [
    {
      "creditId": 0,
      "deleted": 0,
      "userId": "",
      "channelType": 0,
      "num": 0,
      "createTime": "",
      "expiredTime": ""
    }
  ]
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|[CommonResultListCredit](#schemacommonresultlistcredit)|

# 数据模型

<h2 id="tocS_CommonResultInteger">CommonResultInteger</h2>

<a id="schemacommonresultinteger"></a>
<a id="schema_CommonResultInteger"></a>
<a id="tocScommonresultinteger"></a>
<a id="tocscommonresultinteger"></a>

```json
{
  "code": 0,
  "message": "string",
  "result": 0
}

```

### 属性

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|code|integer|false|none||none|
|message|string|false|none||none|
|result|integer|false|none||none|

<h2 id="tocS_Credit">Credit</h2>

<a id="schemacredit"></a>
<a id="schema_Credit"></a>
<a id="tocScredit"></a>
<a id="tocscredit"></a>

```json
{
  "creditId": 0,
  "deleted": 0,
  "userId": "string",
  "channelType": 0,
  "num": 0,
  "createTime": "string",
  "expiredTime": "string"
}

```

### 属性

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|creditId|integer|false|none||none|
|deleted|integer|false|none||0:未删除 1:已删除|
|userId|string|false|none||none|
|channelType|integer|false|none||none|
|num|integer|false|none||none|
|createTime|string|false|none||none|
|expiredTime|string|false|none||none|

<h2 id="tocS_CommonResultListCredit">CommonResultListCredit</h2>

<a id="schemacommonresultlistcredit"></a>
<a id="schema_CommonResultListCredit"></a>
<a id="tocScommonresultlistcredit"></a>
<a id="tocscommonresultlistcredit"></a>

```json
{
  "code": 0,
  "message": "string",
  "result": [
    {
      "creditId": 0,
      "deleted": 0,
      "userId": "string",
      "channelType": 0,
      "num": 0,
      "createTime": "string",
      "expiredTime": "string"
    }
  ]
}

```

### 属性

|名称|类型|必选|约束|中文名|说明|
|---|---|---|---|---|---|
|code|integer|false|none||none|
|message|string|false|none||none|
|result|[[Credit](#schemacredit)]|false|none||none|

