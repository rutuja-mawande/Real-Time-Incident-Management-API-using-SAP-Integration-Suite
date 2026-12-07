import com.sap.gateway.ip.core.customdev.util.Message
import groovy.json.JsonSlurper

def Message processData(Message message) {

    def reader = message.getBody(java.io.Reader)

    // Parse the JSON payload into a Groovy object
    def json = new JsonSlurper().parse(reader)

    // Extract Incident ID and store it as an Exchange Property
    message.setProperty("incidentId", json.incidentId)

    // Extract Customer Name and store it as an Exchange Property
    message.setProperty("customer", json.customer)

    // Extract Severity (HIGH/MEDIUM/LOW) for Router conditions
    message.setProperty("severity", json.severity)

    // Extract Incident Description
    message.setProperty("description", json.description)

    // Return the message to the next integration step
    return message
}