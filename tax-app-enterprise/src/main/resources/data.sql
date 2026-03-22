INSERT INTO rules (config_json,enabled,rule_name,severity)
VALUES ('{"threshold":100000}',true,'HighValueTransaction','HIGH'); 

INSERT INTO rules (config_json,enabled,rule_name,severity)
VALUES ('{"maxRefundRatio":1.0}',true,'RefundValidation','HIGH'); 
INSERT INTO rules (config_json,enabled,rule_name,severity)
VALUES ('{"slabs":[                                                                                                                          
  {"threshold":5000,"requiredRate":0.05},
  {"threshold":20000,"requiredRate":0.12},
  {"threshold":50000,"requiredRate":0.18}
]}',true,'GSTSlabViolation','HIGH');