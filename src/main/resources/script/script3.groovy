import com.sap.gateway.ip.core.customdev.util.Message
import groovy.json.JsonOutput

def Message processData(Message message) {

    def response = [
        status      : "SUCCESS",
        message     : "Incident Created Successfully",
        incidentId  : message.getProperty("incidentId"),
        priority    : message.getProperty("priority"),
        assignedTeam: message.getProperty("assignedTeam"),
        sla         : message.getProperty("sla")
    ]

    message.setBody(JsonOutput.toJson(response))
    message.setHeader("Content-Type", "application/json")

    return message
}