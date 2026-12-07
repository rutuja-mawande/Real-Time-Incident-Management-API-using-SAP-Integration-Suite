import com.sap.gateway.ip.core.customdev.util.Message
import groovy.json.JsonSlurper
import groovy.json.JsonOutput

def Message processData(Message message) {

    // Read the incoming JSON payload as a stream (Recommended by SAP CPI)
    def reader = message.getBody(java.io.Reader)

    // Convert JSON payload into a Groovy object
    def json = new JsonSlurper().parse(reader)

    // Add Priority received from the Router (Exchange Property)
    json.priority = message.getProperty("priority")

    // Set incident status as OPEN
    json.status = "OPEN"

    // Add the team responsible for handling the incident
    json.assignedTeam = message.getProperty("assignedTeam")

    // Add SLA based on incident severity
    json.sla = message.getProperty("sla")

    // Capture current processing timestamp
    json.processedAt = new Date().format("yyyy-MM-dd HH:mm:ss")

    // Convert Groovy object back to formatted JSON
    message.setBody(JsonOutput.prettyPrint(JsonOutput.toJson(json)))

    // Set response content type as JSON
    message.setHeader("Content-Type", "application/json")

    // Return the modified message to the next step
    return message
}